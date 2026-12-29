package inpt.master.data.ai.modelregistry.web;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

/** Version d'API de la requête courante (posée par ApiVersionInterceptor). Défaut : 2 (la plus récente). */
public final class ApiVersion {
    static final String ATTR = "api.version";
    static final String ATTR_IN_PATH = "api.version.in.path";

    private ApiVersion() {}

    static HttpServletRequest request() {
        var a = RequestContextHolder.getRequestAttributes();
        return a instanceof ServletRequestAttributes s ? s.getRequest() : null;
    }

    public static int current() {
        HttpServletRequest r = request();
        Object v = r == null ? null : r.getAttribute(ATTR);
        return v instanceof Integer i ? i : 2;
    }

    public static boolean isV2() { return current() >= 2; }

    /** "/v2" si la version est dans l'URL, sinon "" (liens générés cohérents avec la technique utilisée). */
    public static String pathPrefix() {
        HttpServletRequest r = request();
        boolean inPath = r != null && Boolean.TRUE.equals(r.getAttribute(ATTR_IN_PATH));
        return inPath ? "/v" + current() : "";
    }
}
