package inpt.master.data.ai.modelregistry.service;

import inpt.master.data.ai.modelregistry.dto.*;
import inpt.master.data.ai.modelregistry.entity.*;
import inpt.master.data.ai.modelregistry.exception.ApiException;
import inpt.master.data.ai.modelregistry.repository.ModelRepository;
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

import java.util.ArrayList;
import java.util.Set;

@Service
@Transactional
public class ModelService {

    /** Filtres facultatifs (v2) : recherche texte, framework, tag, nombre de téléchargements. */
    public record ModelFilter(String q, String framework, String tag, Long minDownloads, Long maxDownloads) {
        static ModelFilter none() { return new ModelFilter(null, null, null, null, null); }
    }

    private static final Set<String> SORT = Set.of("name", "framework", "version", "downloads", "publishDate");
    private static final Set<String> FRAMEWORKS = Set.of("pytorch", "tensorflow", "sklearn", "xgboost", "other");

    private final ModelRepository modelRepository;
    private final UserRepository userRepository;

    public ModelService(ModelRepository modelRepository, UserRepository userRepository) {
        this.modelRepository = modelRepository;
        this.userRepository = userRepository;
    }

    /** ownerId et pathTag viennent de l'URL (/users/{id}/models, /tags/{tag}/models) ; les filtres de la query string sont v2 seulement. */
    @Transactional(readOnly = true)
    public ListResponse<ModelPreview> list(ListParams lp, ModelFilter filter, Long ownerId, String pathTag) {
        boolean v2 = ApiVersion.isV2();
        ModelFilter f = v2 ? filter : ModelFilter.none();
        if (ownerId != null && !userRepository.existsById(ownerId)) {
            throw new ApiException(HttpStatus.NOT_FOUND, "RESOURCE_NOT_FOUND", "error.user.notfound", ownerId);
        }
        if (f.framework() != null && !FRAMEWORKS.contains(f.framework())) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "PARAMS_NOT_VALID", "error.framework.invalid", f.framework());
        }
        String tag = pathTag != null ? pathTag : f.tag();
        Pageable pageable = PageUtil.of(lp, v2, SORT, Sort.by(Sort.Direction.DESC, "publishDate"));

        Specification<MLModel> spec = (r, cq, cb) -> cb.conjunction();
        if (ownerId != null) spec = spec.and((r, cq, cb) -> cb.equal(r.get("owner").get("id"), ownerId));
        if (tag != null && !tag.isBlank()) {
            spec = spec.and((r, cq, cb) -> {
                if (cq != null) cq.distinct(true);
                return cb.equal(r.join("tags"), tag);
            });
        }
        if (f.q() != null && !f.q().isBlank()) {
            String like = "%" + f.q().trim().toLowerCase() + "%";
            spec = spec.and((r, cq, cb) -> cb.or(
                    cb.like(cb.lower(r.<String>get("name")), like),
                    cb.like(cb.lower(r.<String>get("description")), like)));
        }
        if (f.framework() != null) spec = spec.and((r, cq, cb) -> cb.equal(r.get("framework"), f.framework()));
        if (f.minDownloads() != null) spec = spec.and((r, cq, cb) -> cb.greaterThanOrEqualTo(r.<Long>get("downloads"), f.minDownloads()));
        if (f.maxDownloads() != null) spec = spec.and((r, cq, cb) -> cb.lessThanOrEqualTo(r.<Long>get("downloads"), f.maxDownloads()));

        Page<MLModel> res = modelRepository.findAll(spec, pageable);
        return new ListResponse<>(res.getContent().stream().map(this::toPreview).toList(),
                res.getTotalElements(), res.getNumber(), lp.limit(),
                Links.page(res.getNumber(), lp.limit(), res.getTotalElements(), v2 && lp.offset() != null));
    }

    @Transactional(readOnly = true)
    public ListResponse<String> getAllTags() {
        var tags = modelRepository.findAllTags();
        return new ListResponse<>(tags, tags.size(), 0, tags.size(), Links.tags());
    }

    @Transactional(readOnly = true)
    public ModelFull getModelById(Long id) {
        return toFull(findModel(id));
    }

    public void checkExists(Long id) {
        if (!modelRepository.existsById(id)) throw notFound(id);
    }

    public ModelFull createModel(ModelCreateRequest r) {
        User owner = userRepository.findById(r.owner()).orElseThrow(() ->
                new ApiException(HttpStatus.NOT_FOUND, "RESOURCE_NOT_FOUND", "error.owner.notfound", r.owner()));
        MLModel m = new MLModel();
        m.setName(r.name());
        m.setDescription(r.description());
        m.setFramework(r.framework());
        m.setVersion(r.version());
        m.setArtifactUrl(r.artifactUrl());
        m.setDownloads(r.downloads() == null ? 0L : r.downloads());
        m.setTags(r.tags() == null ? new ArrayList<>() : new ArrayList<>(r.tags()));
        m.setOwner(owner);
        return toFull(modelRepository.save(m));
    }

    /** Mise à jour partielle ; owner absent du DTO donc non modifiable. */
    public ModelFull updateModel(Long id, ModelUpdateRequest r) {
        MLModel m = findModel(id);
        if (r.name() != null) m.setName(r.name());
        if (r.description() != null) m.setDescription(r.description());
        if (r.framework() != null) m.setFramework(r.framework());
        if (r.version() != null) m.setVersion(r.version());
        if (r.artifactUrl() != null) m.setArtifactUrl(r.artifactUrl());
        if (r.downloads() != null) m.setDownloads(r.downloads());
        if (r.tags() != null) m.setTags(new ArrayList<>(r.tags()));
        return toFull(modelRepository.save(m));
    }

    /** Supprime aussi (cascade JPA) les évaluations du modèle. */
    public Long deleteModel(Long id) {
        modelRepository.delete(findModel(id));
        return id;
    }

    private MLModel findModel(Long id) {
        return modelRepository.findById(id).orElseThrow(() -> notFound(id));
    }

    private ApiException notFound(Long id) {
        return new ApiException(HttpStatus.NOT_FOUND, "RESOURCE_NOT_FOUND", "error.model.notfound", id);
    }

    private ModelPreview toPreview(MLModel m) {
        String d = m.getDescription();
        if (d != null && d.length() > 50) d = d.substring(0, 50);
        return new ModelPreview(m.getId().toString(), m.getName(), d, m.getFramework(), m.getVersion(),
                m.getDownloads(), new ArrayList<>(m.getTags()), DateFmt.dateTime(m.getPublishDate()),
                userPreview(m.getOwner()), Links.modelPreview(m.getId(), m.getOwner().getId()));
    }

    private ModelFull toFull(MLModel m) {
        return new ModelFull(m.getId().toString(), m.getName(), m.getDescription(), m.getFramework(), m.getVersion(),
                m.getArtifactUrl(), m.getDownloads(), new ArrayList<>(m.getTags()),
                DateFmt.dateTime(m.getPublishDate()), userPreview(m.getOwner()),
                Links.model(m.getId(), m.getOwner().getId()));
    }

    private UserPreview userPreview(User u) {
        return new UserPreview(u.getId().toString(), u.getTitle(), u.getFirstName(), u.getLastName(),
                u.getPicture(), Links.userPreview(u.getId()));
    }
}
