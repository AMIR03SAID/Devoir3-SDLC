package inpt.master.data.ai.modelregistry.controller;

import inpt.master.data.ai.modelregistry.dto.*;
import inpt.master.data.ai.modelregistry.service.EvaluationService;
import inpt.master.data.ai.modelregistry.service.EvaluationService.EvalFilter;
import inpt.master.data.ai.modelregistry.service.ListParams;
import inpt.master.data.ai.modelregistry.web.GetNegotiated;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping({"/api/evaluations", "/api/v{version}/evaluations"})
@Tag(name = "Evaluations", description = "Évaluations des modèles")
@ApiResponses({
        @ApiResponse(responseCode = "400", description = "PARAMS_NOT_VALID ou BODY_NOT_VALID",
                content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "404", description = "RESOURCE_NOT_FOUND ou PATH_NOT_FOUND",
                content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "500", description = "SERVER_ERROR",
                content = @Content(schema = @Schema(implementation = ApiError.class)))})
public class EvaluationController {

    private final EvaluationService evaluationService;

    public EvaluationController(EvaluationService evaluationService) {
        this.evaluationService = evaluationService;
    }

    @GetNegotiated
    @Operation(summary = "Lister / filtrer les évaluations", description = Docs.LIST + " Tri par défaut : date décroissante.")
    public ListResponse<EvaluationResponse> list(
            @Parameter(description = Docs.PAGE) @RequestParam(required = false) Integer page,
            @Parameter(description = Docs.LIMIT) @RequestParam(defaultValue = "10") int limit,
            @Parameter(description = Docs.OFFSET) @RequestParam(required = false) Integer offset,
            @Parameter(description = Docs.SORT + "metric, value, datasetName, publishDate") @RequestParam(required = false) List<String> sort,
            @Parameter(description = "Filtre par métrique : accuracy, f1, auc, rmse, mae (v2)") @RequestParam(required = false) String metric,
            @Parameter(description = "Valeur minimum (v2)") @RequestParam(required = false) Double minValue,
            @Parameter(description = "Valeur maximum (v2)") @RequestParam(required = false) Double maxValue,
            @Parameter(description = "Recherche dans le nom du jeu de données (v2)") @RequestParam(required = false) String datasetName) {
        return evaluationService.list(new ListParams(page, limit, offset, sort),
                new EvalFilter(metric, minValue, maxValue, datasetName), null, null);
    }

    @GetNegotiated("/{id}")
    @Operation(summary = "Consulter une évaluation")
    public EvaluationResponse get(@PathVariable Long id) {
        return evaluationService.getEvaluationById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Créer une évaluation",
            description = "author, model, metric et value sont obligatoires. value entre 0 et 1 pour accuracy, f1, auc ; >= 0 pour rmse, mae.")
    public EvaluationResponse create(@Valid @RequestBody EvaluationCreateRequest request) {
        return evaluationService.createEvaluation(request);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer une évaluation", description = "Renvoie {\"id\": ...}.")
    public Map<String, Long> delete(@PathVariable Long id) {
        return Map.of("id", evaluationService.deleteEvaluation(id));
    }
}
