package inpt.master.data.ai.modelregistry.service;

import inpt.master.data.ai.modelregistry.dto.*;
import inpt.master.data.ai.modelregistry.entity.*;
import inpt.master.data.ai.modelregistry.exception.ApiException;
import inpt.master.data.ai.modelregistry.repository.EvaluationRepository;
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

import java.util.Set;

@Service
@Transactional
public class EvaluationService {

    /** Filtres facultatifs (v2) : métrique, intervalle de valeurs, nom du jeu de données. */
    public record EvalFilter(String metric, Double minValue, Double maxValue, String datasetName) {}

    private static final Set<String> RATIO_METRICS = Set.of("accuracy", "f1", "auc");
    private static final Set<String> SORT = Set.of("metric", "value", "datasetName", "publishDate");

    private final EvaluationRepository evaluationRepository;
    private final UserRepository userRepository;
    private final ModelRepository modelRepository;

    public EvaluationService(EvaluationRepository evaluationRepository, UserRepository userRepository,
                             ModelRepository modelRepository) {
        this.evaluationRepository = evaluationRepository;
        this.userRepository = userRepository;
        this.modelRepository = modelRepository;
    }

    /** modelId / authorId viennent de l'URL (/models/{id}/evaluations, /users/{id}/evaluations). */
    @Transactional(readOnly = true)
    public ListResponse<EvaluationResponse> list(ListParams lp, EvalFilter filter, Long modelId, Long authorId) {
        boolean v2 = ApiVersion.isV2();
        EvalFilter f = v2 ? filter : new EvalFilter(null, null, null, null);
        if (modelId != null && !modelRepository.existsById(modelId)) {
            throw new ApiException(HttpStatus.NOT_FOUND, "RESOURCE_NOT_FOUND", "error.model.notfound", modelId);
        }
        if (authorId != null && !userRepository.existsById(authorId)) {
            throw new ApiException(HttpStatus.NOT_FOUND, "RESOURCE_NOT_FOUND", "error.user.notfound", authorId);
        }
        Pageable pageable = PageUtil.of(lp, v2, SORT, Sort.by(Sort.Direction.DESC, "publishDate"));

        Specification<Evaluation> spec = (r, cq, cb) -> cb.conjunction();
        if (modelId != null) spec = spec.and((r, cq, cb) -> cb.equal(r.get("model").get("id"), modelId));
        if (authorId != null) spec = spec.and((r, cq, cb) -> cb.equal(r.get("author").get("id"), authorId));
        if (f.metric() != null) spec = spec.and((r, cq, cb) -> cb.equal(r.get("metric"), f.metric()));
        if (f.minValue() != null) spec = spec.and((r, cq, cb) -> cb.greaterThanOrEqualTo(r.<Double>get("value"), f.minValue()));
        if (f.maxValue() != null) spec = spec.and((r, cq, cb) -> cb.lessThanOrEqualTo(r.<Double>get("value"), f.maxValue()));
        if (f.datasetName() != null && !f.datasetName().isBlank()) {
            String like = "%" + f.datasetName().trim().toLowerCase() + "%";
            spec = spec.and((r, cq, cb) -> cb.like(cb.lower(r.<String>get("datasetName")), like));
        }
        Page<Evaluation> res = evaluationRepository.findAll(spec, pageable);
        return new ListResponse<>(res.getContent().stream().map(this::toResponse).toList(),
                res.getTotalElements(), res.getNumber(), lp.limit(),
                Links.page(res.getNumber(), lp.limit(), res.getTotalElements(), v2 && lp.offset() != null));
    }

    @Transactional(readOnly = true)
    public EvaluationResponse getEvaluationById(Long id) {
        return toResponse(findEvaluation(id));
    }

    public EvaluationResponse createEvaluation(EvaluationCreateRequest r) {
        checkValue(r.metric(), r.value());
        User author = userRepository.findById(r.author()).orElseThrow(() ->
                new ApiException(HttpStatus.NOT_FOUND, "RESOURCE_NOT_FOUND", "error.author.notfound", r.author()));
        MLModel model = modelRepository.findById(r.model()).orElseThrow(() ->
                new ApiException(HttpStatus.NOT_FOUND, "RESOURCE_NOT_FOUND", "error.model.notfound", r.model()));
        Evaluation e = new Evaluation();
        e.setMetric(r.metric());
        e.setValue(r.value());
        e.setDatasetName(r.datasetName());
        e.setComment(r.comment());
        e.setAuthor(author);
        e.setModel(model);
        return toResponse(evaluationRepository.save(e));
    }

    public Long deleteEvaluation(Long id) {
        evaluationRepository.delete(findEvaluation(id));
        return id;
    }

    /** accuracy/f1/auc : [0,1] ; rmse/mae : >= 0. */
    private void checkValue(String metric, Double value) {
        boolean ratio = RATIO_METRICS.contains(metric);
        if (value < 0 || (ratio && value > 1)) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "BODY_NOT_VALID",
                    ratio ? "error.eval.ratio" : "error.eval.positive", metric);
        }
    }

    private Evaluation findEvaluation(Long id) {
        return evaluationRepository.findById(id).orElseThrow(() ->
                new ApiException(HttpStatus.NOT_FOUND, "RESOURCE_NOT_FOUND", "error.evaluation.notfound", id));
    }

    private EvaluationResponse toResponse(Evaluation e) {
        User a = e.getAuthor();
        UserPreview author = new UserPreview(a.getId().toString(), a.getTitle(), a.getFirstName(), a.getLastName(),
                a.getPicture(), Links.userPreview(a.getId()));
        return new EvaluationResponse(e.getId().toString(), e.getMetric(), e.getValue(), e.getDatasetName(),
                e.getComment(), author, e.getModel().getId().toString(), DateFmt.dateTime(e.getPublishDate()),
                Links.evaluation(e.getId(), e.getModel().getId(), a.getId()));
    }
}
