package inpt.master.data.ai.modelregistry.controller;

import inpt.master.data.ai.modelregistry.dto.*;
import inpt.master.data.ai.modelregistry.service.EvaluationService;
import inpt.master.data.ai.modelregistry.service.EvaluationService.EvalFilter;
import inpt.master.data.ai.modelregistry.service.ListParams;
import inpt.master.data.ai.modelregistry.service.ModelService;
import inpt.master.data.ai.modelregistry.service.ModelService.ModelFilter;
import inpt.master.data.ai.modelregistry.service.UserService;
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
@RequestMapping({"/api/users", "/api/v{version}/users"})
@Tag(name = "Users", description = "Utilisateurs du registre")
@ApiResponses({
        @ApiResponse(responseCode = "400", description = "PARAMS_NOT_VALID ou BODY_NOT_VALID",
                content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "404", description = "RESOURCE_NOT_FOUND ou PATH_NOT_FOUND",
                content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "500", description = "SERVER_ERROR",
                content = @Content(schema = @Schema(implementation = ApiError.class)))})
public class UserController {

    private final UserService userService;
    private final ModelService modelService;
    private final EvaluationService evaluationService;

    public UserController(UserService userService, ModelService modelService, EvaluationService evaluationService) {
        this.userService = userService;
        this.modelService = modelService;
        this.evaluationService = evaluationService;
    }

    @GetNegotiated
    @Operation(summary = "Lister les utilisateurs", description = Docs.LIST + " Tri par défaut : date d'inscription décroissante.")
    public ListResponse<UserPreview> list(
            @Parameter(description = Docs.PAGE) @RequestParam(required = false) Integer page,
            @Parameter(description = Docs.LIMIT) @RequestParam(defaultValue = "10") int limit,
            @Parameter(description = Docs.OFFSET) @RequestParam(required = false) Integer offset,
            @Parameter(description = Docs.SORT + "firstName, lastName, email, organization, registerDate") @RequestParam(required = false) List<String> sort,
            @Parameter(description = "Recherche dans prénom, nom, email, organisation (v2)") @RequestParam(required = false) String q,
            @Parameter(description = "Filtre par organisation exacte (v2)") @RequestParam(required = false) String organization) {
        return userService.list(new ListParams(page, limit, offset, sort), q, organization);
    }

    @GetNegotiated("/{id}")
    @Operation(summary = "Consulter un utilisateur (données complètes)")
    public UserFull get(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Créer un utilisateur", description = "firstName, lastName et email sont obligatoires. dateOfBirth au format ISO yyyy-MM-dd.")
    public UserFull create(@Valid @RequestBody UserCreateRequest request) {
        return userService.createUser(request);
    }

    @PatchMapping("/{id}")
    @Operation(summary = "Modifier partiellement un utilisateur", description = "Seuls les champs envoyés sont modifiés. La modification de email est interdite (400).")
    public UserFull update(@PathVariable Long id, @Valid @RequestBody UserUpdateRequest request) {
        return userService.updateUser(id, request);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un utilisateur", description = "Supprime en cascade ses modèles, leurs évaluations et les évaluations qu'il a publiées. Renvoie {\"id\": ...}.")
    public Map<String, Long> delete(@PathVariable Long id) {
        return Map.of("id", userService.deleteUser(id));
    }

    @GetNegotiated("/{id}/models")
    @Operation(summary = "Lister les modèles d'un utilisateur", description = Docs.LIST)
    public ListResponse<ModelPreview> models(
            @PathVariable Long id,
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
                new ModelFilter(q, framework, tag, minDownloads, maxDownloads), id, null);
    }

    @GetNegotiated("/{id}/evaluations")
    @Operation(summary = "Lister les évaluations publiées par un utilisateur", description = Docs.LIST)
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
                new EvalFilter(metric, minValue, maxValue, datasetName), null, id);
    }
}
