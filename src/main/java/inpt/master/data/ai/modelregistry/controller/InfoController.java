package inpt.master.data.ai.modelregistry.controller;

import inpt.master.data.ai.modelregistry.web.ApiVersion;
import inpt.master.data.ai.modelregistry.web.GetNegotiated;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/** Expose le commit Git de l'image déployée (traçabilité du pipeline CI/CD). */
@RestController
@RequestMapping({"/api/info", "/api/v{version}/info"})
@Tag(name = "Root", description = "Point d'entrée de l'API (découverte des liens)")
public class InfoController {

    @Value("${app.commit:unknown}")
    private String commit;

    @GetNegotiated
    @Operation(summary = "Informations sur l'application et le commit déployé")
    public Map<String, String> info() {
        return Map.of("application", "model-registry", "commit", commit, "apiVersion", String.valueOf(ApiVersion.current()));
    }
}
