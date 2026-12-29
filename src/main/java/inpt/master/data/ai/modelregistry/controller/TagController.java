package inpt.master.data.ai.modelregistry.controller;

import inpt.master.data.ai.modelregistry.dto.*;
import inpt.master.data.ai.modelregistry.service.ListParams;
import inpt.master.data.ai.modelregistry.service.ModelService;
import inpt.master.data.ai.modelregistry.service.ModelService.ModelFilter;
import inpt.master.data.ai.modelregistry.web.GetNegotiated;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping({"/api/tags", "/api/v{version}/tags"})
@Tag(name = "Tags", description = "Tags des modèles")
public class TagController {

    private final ModelService modelService;

    public TagController(ModelService modelService) {
        this.modelService = modelService;
    }

    @GetNegotiated
    @Operation(summary = "Lister les tags")
    public ListResponse<String> list() {
        return modelService.getAllTags();
    }

    @GetNegotiated("/{tag}/models")
    @Operation(summary = "Lister les modèles d'un tag", description = Docs.LIST)
    public ListResponse<ModelPreview> models(
            @PathVariable String tag,
            @Parameter(description = Docs.PAGE) @RequestParam(required = false) Integer page,
            @Parameter(description = Docs.LIMIT) @RequestParam(defaultValue = "10") int limit,
            @Parameter(description = Docs.OFFSET) @RequestParam(required = false) Integer offset,
            @Parameter(description = Docs.SORT + "name, framework, version, downloads, publishDate") @RequestParam(required = false) List<String> sort,
            @Parameter(description = "Recherche dans le nom et la description (v2)") @RequestParam(required = false) String q,
            @Parameter(description = "Filtre par framework (v2)") @RequestParam(required = false) String framework,
            @Parameter(description = "Téléchargements minimum (v2)") @RequestParam(required = false) Long minDownloads,
            @Parameter(description = "Téléchargements maximum (v2)") @RequestParam(required = false) Long maxDownloads) {
        return modelService.list(new ListParams(page, limit, offset, sort),
                new ModelFilter(q, framework, null, minDownloads, maxDownloads), null, tag);
    }
}
