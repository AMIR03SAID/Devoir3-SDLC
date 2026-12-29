package inpt.master.data.ai.modelregistry.controller;

import inpt.master.data.ai.modelregistry.dto.*;
import inpt.master.data.ai.modelregistry.service.EvaluationService;
import inpt.master.data.ai.modelregistry.service.EvaluationService.EvalFilter;
import inpt.master.data.ai.modelregistry.service.ListParams;
import inpt.master.data.ai.modelregistry.service.ModelService;
import inpt.master.data.ai.modelregistry.service.ModelService.ModelFilter;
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
@RequestMapping({"/api/models", "/api/v{version}/models"})
@Tag(name = "Models", description = "Modèles de Machine Learning")
@ApiResponses({
        @ApiResponse(responseCode = "400", description = "PARAMS_NOT_VALID ou BODY_NOT_VALID",
                content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "404", description = "RESOURCE_NOT_FOUND ou PATH_NOT_FOUND",
                content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "500", description = "SERVER_ERROR",
                content = @Content(schema = @Schema(implementation = ApiError.class)))})
public class ModelController {

    private final ModelService modelService;
    private final EvaluationService evaluationService;

    public ModelController(ModelService modelService, EvaluationService evaluationService) {
        this.modelService = modelService;
        this.evaluationService = evaluationService;
    }

    @GetNegotiated
    @Operation(summary = "Lister / rechercher les modèles", description = Docs.LIST + " Tri par défaut : date de publication décroissante.")
    public ListResponse<ModelPreview> list(
            @Parameter(description = Docs.PAGE) @RequestParam(required = false) Integer page,
            @Parameter(description = Docs.LIMIT) @RequestParam(defaultValue = "10") int limit,
            @Parameter(description = Docs.OFFSET) @RequestParam(required = false) Integer offset,
            @Parameter(description = Docs.SORT + "name, framework, version, downloads, publishDate") @RequestParam(required = false) List<String> sort,
            @Parameter(description = "Recherche dans le nom et la description (v2)") @RequestParam(required = false) String q,
            @Parameter(description = "Filtre : pytorch, tensorflow, sklearn, xgboost, other (v2)") @RequestParam(required = false) String framework,
            @Parameter(description = "Filtre par tag (v2)") @RequestParam(required = false) String tag,
            @Parameter(description = "Téléchargements minimum (v2)") @RequestParam(required = false) Long minDownloads,
            @Parameter(description = "Téléchargements maximum (v2)") @RequestParam(required = false) Long maxDownloads) {
        return modelService.list(new ListParams(page, limit, offset, sort),
                new ModelFilter(q, framework, tag, minDownloads, maxDownloads), null, null);
    }

    @GetNegotiated("/{id}")
    @Operation(summary = "Consulter un modèle (données complètes)")
    public ModelFull get(@PathVariable Long id) {
        return modelService.getModelById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Créer un modèle", description = "owner, name, framework et version sont obligatoires.")
    public ModelFull create(@Valid @RequestBody ModelCreateRequest request) {
        return modelService.createModel(request);
    }

    @PatchMapping("/{id}")
    @Operation(summary = "Modifier partiellement un modèle", description = "La modification de owner est interdite (400).")
    public ModelFull update(@PathVariable Long id, @Valid @RequestBody ModelUpdateRequest request) {
        return modelService.updateModel(id, request);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un modèle", description = "Supprime aussi ses évaluations. Renvoie {\"id\": ...}.")
    public Map<String, Long> delete(@PathVariable Long id) {
        return Map.of("id", modelService.deleteModel(id));
    }

    @GetNegotiated("/{id}/evaluations")
    @Operation(summary = "Lister les évaluations d'un modèle", description = Docs.LIST)
    public ListResponse<EvaluationResponse> evaluations(
            @PathVariable Long id,
            @Parameter(description = Docs.PAGE) @RequestParam(required = false) Integer page,
            @Parameter(description = Docs.LIMIT) @RequestParam(defaultValue = "10") int limit,
            @Parameter(description = Docs.OFFSET) @RequestParam(required = false) Integer offset,
            @Parameter(description = Docs.SORT + "metric, value, datasetName, publishDate") @RequestParam(required = false) List<String> sort,
            @Parameter(description = "Filtre par métrique : accuracy, f1, auc, rmse, mae (v2)") @RequestParam(required = false) String metric,
            @Parameter(description = "Valeur minimum (v2)") @RequestParam(required = false) Double minValue,
            @Parameter(description = "Valeur maximum (v2)") @RequestParam(required = false) Double maxValue,
            @Parameter(description = "Recherche dans le nom du jeu de données (v2)") @RequestParam(required = false) String datasetName) {
        return evaluationService.list(new ListParams(page, limit, offset, sort),
                new EvalFilter(metric, minValue, maxValue, datasetName), id, null);
    }
}
