package inpt.master.data.ai.modelregistry.web;

import inpt.master.data.ai.modelregistry.dto.Link;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Supplier;

/** Construction des liens HATEOAS (niveau 3 de Richardson). Uniquement en v2 : en v1 les méthodes renvoient null. */
public final class Links {

    private Links() {}

    private static String base() {
        return ServletUriComponentsBuilder.fromCurrentContextPath().path("/api" + ApiVersion.pathPrefix()).build().toUriString();
    }

    private static Link get(String path) { return new Link(base() + path, null, null); }

    private static Link op(String path, String method) { return new Link(base() + path, method, null); }

    private static Map<String, Link> v2(Supplier<Map<String, Link>> s) { return ApiVersion.isV2() ? s.get() : null; }

    public static Map<String, Link> userPreview(Long id) {
        return v2(() -> {
            Map<String, Link> m = new LinkedHashMap<>();
            m.put("self", get("/users/" + id));
            return m;
        });
    }

    public static Map<String, Link> user(Long id) {
        return v2(() -> {
            Map<String, Link> m = new LinkedHashMap<>();
            m.put("self", get("/users/" + id));
            m.put("collection", get("/users"));
            m.put("models", get("/users/" + id + "/models"));
            m.put("evaluations", get("/users/" + id + "/evaluations"));
            m.put("update", op("/users/" + id, "PATCH"));
            m.put("delete", op("/users/" + id, "DELETE"));
            return m;
        });
    }

    public static Map<String, Link> modelPreview(Long id, Long ownerId) {
        return v2(() -> {
            Map<String, Link> m = new LinkedHashMap<>();
            m.put("self", get("/models/" + id));
            m.put("owner", get("/users/" + ownerId));
            return m;
        });
    }

    public static Map<String, Link> model(Long id, Long ownerId) {
        return v2(() -> {
            Map<String, Link> m = new LinkedHashMap<>();
            m.put("self", get("/models/" + id));
            m.put("collection", get("/models"));
            m.put("owner", get("/users/" + ownerId));
            m.put("evaluations", get("/models/" + id + "/evaluations"));
            m.put("update", op("/models/" + id, "PATCH"));
            m.put("delete", op("/models/" + id, "DELETE"));
            return m;
        });
    }

    public static Map<String, Link> evaluation(Long id, Long modelId, Long authorId) {
        return v2(() -> {
            Map<String, Link> m = new LinkedHashMap<>();
            m.put("self", get("/evaluations/" + id));
            m.put("collection", get("/evaluations"));
            m.put("model", get("/models/" + modelId));
            m.put("author", get("/users/" + authorId));
            m.put("delete", op("/evaluations/" + id, "DELETE"));
            return m;
        });
    }

    public static Map<String, Link> tags() {
        return v2(() -> {
            Map<String, Link> m = new LinkedHashMap<>();
            m.put("self", get("/tags"));
            m.put("models-by-tag", new Link(base() + "/tags/{tag}/models", null, true));
            return m;
        });
    }

    /** Point d'entrée de l'API : permet de découvrir toutes les ressources sans connaître les URLs. */
    public static Map<String, Link> root() {
        return v2(() -> {
            Map<String, Link> m = new LinkedHashMap<>();
            m.put("self", get(""));
            m.put("users", get("/users"));
            m.put("models", get("/models"));
            m.put("evaluations", get("/evaluations"));
            m.put("tags", get("/tags"));
            m.put("info", get("/info"));
            String host = ServletUriComponentsBuilder.fromCurrentContextPath().build().toUriString();
            m.put("documentation", new Link(host + "/swagger-ui.html", null, null));
            m.put("openapi", new Link(host + "/v3/api-docs", null, null));
            return m;
        });
    }

    /** Liens de pagination (self/first/prev/next/last) + en-tête HTTP Link (RFC 8288). */
    public static Map<String, Link> page(int page, int limit, long total, boolean offsetStyle) {
        if (!ApiVersion.isV2()) return null;
        int last = Math.max(0, (int) ((total + limit - 1) / limit) - 1);
        Map<String, Link> m = new LinkedHashMap<>();
        m.put("self", new Link(at(page, limit, offsetStyle), null, null));
        m.put("first", new Link(at(0, limit, offsetStyle), null, null));
        if (page > 0) m.put("prev", new Link(at(Math.min(page - 1, last), limit, offsetStyle), null, null));
        if (page < last) m.put("next", new Link(at(page + 1, limit, offsetStyle), null, null));
        m.put("last", new Link(at(last, limit, offsetStyle), null, null));
        writeLinkHeader(m);
        return m;
    }

    private static String at(int page, int limit, boolean offsetStyle) {
        UriComponentsBuilder b = ServletUriComponentsBuilder.fromCurrentRequest().replaceQueryParam("limit", limit);
        if (offsetStyle) {
            b.replaceQueryParam("page").replaceQueryParam("offset", page * limit);
        } else {
            b.replaceQueryParam("offset").replaceQueryParam("page", page);
        }
        return b.build().toUriString();
    }

    private static void writeLinkHeader(Map<String, Link> links) {
        if (!(RequestContextHolder.getRequestAttributes() instanceof ServletRequestAttributes attrs)) return;
        HttpServletResponse response = attrs.getResponse();
        if (response == null) return;
        StringBuilder sb = new StringBuilder();
        for (String rel : new String[]{"first", "prev", "next", "last"}) {
            Link l = links.get(rel);
            if (l != null) {
                if (sb.length() > 0) sb.append(", ");
                sb.append('<').append(l.href()).append(">; rel=\"").append(rel).append('"');
            }
        }
        response.setHeader("Link", sb.toString());
    }
}
