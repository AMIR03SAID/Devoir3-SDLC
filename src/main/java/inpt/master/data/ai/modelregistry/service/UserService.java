package inpt.master.data.ai.modelregistry.service;

import inpt.master.data.ai.modelregistry.dto.*;
import inpt.master.data.ai.modelregistry.entity.*;
import inpt.master.data.ai.modelregistry.exception.ApiException;
import inpt.master.data.ai.modelregistry.repository.UserRepository;
import inpt.master.data.ai.modelregistry.web.ApiVersion;
import inpt.master.data.ai.modelregistry.web.DateFmt;
import inpt.master.data.ai.modelregistry.web.Links;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Set;

@Service
@Transactional
public class UserService {

    private static final Set<String> SORT = Set.of("firstName", "lastName", "email", "organization", "registerDate");

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional(readOnly = true)
    public ListResponse<UserPreview> list(ListParams lp, String q, String organization) {
        boolean v2 = ApiVersion.isV2();
        Pageable pageable = PageUtil.of(lp, v2, SORT, Sort.by(Sort.Direction.DESC, "registerDate"));
        Specification<User> spec = (r, cq, cb) -> cb.conjunction();
        if (v2 && q != null && !q.isBlank()) {
            String like = "%" + q.trim().toLowerCase() + "%";
            spec = spec.and((r, cq, cb) -> cb.or(
                    cb.like(cb.lower(r.<String>get("firstName")), like),
                    cb.like(cb.lower(r.<String>get("lastName")), like),
                    cb.like(cb.lower(r.<String>get("email")), like),
                    cb.like(cb.lower(r.<String>get("organization")), like)));
        }
        if (v2 && organization != null && !organization.isBlank()) {
            String org = organization.trim().toLowerCase();
            spec = spec.and((r, cq, cb) -> cb.equal(cb.lower(r.<String>get("organization")), org));
        }
        Page<User> res = userRepository.findAll(spec, pageable);
        return new ListResponse<>(res.getContent().stream().map(this::toPreview).toList(),
                res.getTotalElements(), res.getNumber(), lp.limit(),
                Links.page(res.getNumber(), lp.limit(), res.getTotalElements(), v2 && lp.offset() != null));
    }

    @Transactional(readOnly = true)
    public UserFull getUserById(Long id) {
        return toFull(findUser(id));
    }

    public void checkExists(Long id) {
        if (!userRepository.existsById(id)) throw notFound(id);
    }

    public UserFull createUser(UserCreateRequest request) {
        checkDateOfBirth(request.dateOfBirth());
        if (userRepository.existsByEmail(request.email())) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "BODY_NOT_VALID", "error.email.used");
        }
        User user = new User();
        user.setTitle(request.title() == null ? "" : request.title());
        user.setFirstName(request.firstName());
        user.setLastName(request.lastName());
        user.setEmail(request.email());
        user.setOrganization(request.organization());
        user.setDateOfBirth(request.dateOfBirth());
        user.setPhone(request.phone());
        user.setPicture(request.picture());
        user.setLocation(mergeLocation(null, request.location()));
        return toFull(userRepository.save(user));
    }

    public UserFull updateUser(Long id, UserUpdateRequest request) {
        User user = findUser(id);
        checkDateOfBirth(request.dateOfBirth());
        if (request.title() != null) user.setTitle(request.title());
        if (request.firstName() != null) user.setFirstName(request.firstName());
        if (request.lastName() != null) user.setLastName(request.lastName());
        if (request.organization() != null) user.setOrganization(request.organization());
        if (request.dateOfBirth() != null) user.setDateOfBirth(request.dateOfBirth());
        if (request.phone() != null) user.setPhone(request.phone());
        if (request.picture() != null) user.setPicture(request.picture());
        if (request.location() != null) user.setLocation(mergeLocation(user.getLocation(), request.location()));
        return toFull(userRepository.save(user));
    }

    /** Supprime aussi (cascade JPA) ses modèles, leurs évaluations et les évaluations qu'il a publiées. */
    public Long deleteUser(Long id) {
        userRepository.delete(findUser(id));
        return id;
    }

    private void checkDateOfBirth(LocalDate d) {
        if (d != null && (d.isBefore(LocalDate.of(1900, 1, 1)) || d.isAfter(LocalDate.now()))) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "BODY_NOT_VALID", "error.dob.range");
        }
    }

    private User findUser(Long id) {
        return userRepository.findById(id).orElseThrow(() -> notFound(id));
    }

    private ApiException notFound(Long id) {
        return new ApiException(HttpStatus.NOT_FOUND, "RESOURCE_NOT_FOUND", "error.user.notfound", id);
    }

    private UserPreview toPreview(User u) {
        return new UserPreview(u.getId().toString(), u.getTitle(), u.getFirstName(), u.getLastName(),
                u.getPicture(), Links.userPreview(u.getId()));
    }

    private UserFull toFull(User u) {
        Location l = u.getLocation();
        LocationDto loc = l == null ? null
                : new LocationDto(l.getStreet(), l.getCity(), l.getState(), l.getCountry(), l.getTimezone());
        return new UserFull(u.getId().toString(), u.getTitle(), u.getFirstName(), u.getLastName(), u.getEmail(),
                u.getOrganization(), DateFmt.date(u.getDateOfBirth()), DateFmt.dateTime(u.getRegisterDate()),
                u.getPhone(), u.getPicture(), loc, Links.user(u.getId()));
    }

    private Location mergeLocation(Location existing, LocationDto dto) {
        if (dto == null) return existing;
        Location l = existing == null ? new Location() : existing;
        if (dto.street() != null) l.setStreet(dto.street());
        if (dto.city() != null) l.setCity(dto.city());
        if (dto.state() != null) l.setState(dto.state());
        if (dto.country() != null) l.setCountry(dto.country());
        if (dto.timezone() != null) l.setTimezone(dto.timezone());
        return l;
    }
}
