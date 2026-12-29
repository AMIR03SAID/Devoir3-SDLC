package inpt.master.data.ai.modelregistry.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.media.StringSchema;
import io.swagger.v3.oas.models.parameters.HeaderParameter;
import org.springdoc.core.customizers.OperationCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI().info(new Info()
                .title("ML Model Registry API")
                .version("2.0.0")
                .description("""
                        API REST d'un registre de modèles de Machine Learning.

                        **Versionnement** : dans l'URI (`/api/v1/...`, `/api/v2/...`) ou avec l'en-tête `X-API-Version: 1|2` \
                        sur `/api/...` (défaut : 2). La v2 ajoute les liens HATEOAS, la recherche, les filtres, le tri et l'offset.

                        **Négociation de contenu** : `Accept: application/json` (défaut), `text/csv`, `application/xml`, avec coefficients q.

                        **Compression** : `Accept-Encoding: gzip, deflate` avec coefficients q.

                        **Cache** : `Cache-Control`, `ETag` / `If-None-Match` (304), `Vary`.

                        **Langue** : `Accept-Language: fr|en` ou `?lang=fr|en` (messages d'erreur et format des dates).

                        **Erreurs** : PARAMS_NOT_VALID, BODY_NOT_VALID, RESOURCE_NOT_FOUND, PATH_NOT_FOUND, SERVER_ERROR.""")
                .contact(new Contact().name("Master Data et IA")));
    }

    /** Ajoute à chaque opération les en-têtes communs (version, langue). */
    @Bean
    public OperationCustomizer commonHeaders() {
        return (operation, handlerMethod) -> {
            operation.addParametersItem(new HeaderParameter().name("X-API-Version").required(false)
                    .description("Version de l'API (1 ou 2) quand elle n'est pas dans l'URI. Défaut : 2")
                    .schema(new StringSchema()));
            operation.addParametersItem(new HeaderParameter().name("Accept-Language").required(false)
                    .description("Langue des messages et des dates : fr ou en (ou paramètre ?lang=)")
                    .schema(new StringSchema()));
            return operation;
        };
    }
}
