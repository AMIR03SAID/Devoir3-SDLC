package inpt.master.data.ai.modelregistry.controller;

import inpt.master.data.ai.modelregistry.web.ApiVersion;
import inpt.master.data.ai.modelregistry.web.GetNegotiated;
import inpt.master.data.ai.modelregistry.web.Links;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;

/** Point d'entrée HATEOAS : les clients découvrent les ressources à partir de GET /api. */
@RestController
@RequestMapping({"/api", "/api/v{version}"})
@Tag(name = "Root", description = "Point d'entrée de l'API (découverte des liens)")
public class RootController {

    @GetNegotiated
    @Operation(summary = "Point d'entrée de l'API", description = "En v2, renvoie les liens vers toutes les ressources (HATEOAS).")
    public Map<String, Object> root() {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("application", "model-registry");
        body.put("version", ApiVersion.current());
        var links = Links.root();
        if (links != null) body.put("_links", links);
        return body;
    }
}
