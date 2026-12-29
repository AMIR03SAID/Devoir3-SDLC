package inpt.master.data.ai.modelregistry.web;

import inpt.master.data.ai.modelregistry.exception.ApiException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.CacheControl;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Versionnement avec deux techniques :
 *  1. dans l'URI      : /api/v1/models, /api/v2/models
 *  2. en-tête custom  : X-API-Version: 1|2 sur /api/models
 * Pose aussi Content-Language, Vary et (sur GET) Cache-Control.
 */
public class ApiVersionInterceptor implements HandlerInterceptor {

    private static final Pattern PATH_VERSION = Pattern.compile("^/api/v(\\d+)(/.*)?$");

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        String uri = request.getRequestURI().substring(request.getContextPath().length());
        Matcher m = PATH_VERSION.matcher(uri);
        int version;
        boolean inPath = m.matches();
        if (inPath) {
            version = parse(m.group(1));
        } else {
            String h = request.getHeader("X-API-Version");
            version = (h == null || h.isBlank()) ? 2 : parse(h.trim());
        }
        request.setAttribute(ApiVersion.ATTR, version);
        request.setAttribute(ApiVersion.ATTR_IN_PATH, inPath);

        response.setHeader("X-API-Version", String.valueOf(version));
        response.setHeader(HttpHeaders.CONTENT_LANGUAGE, LocaleContextHolder.getLocale().getLanguage());
        response.addHeader(HttpHeaders.VARY, "Accept, Accept-Language, X-API-Version");
        if ("GET".equals(request.getMethod())) {
            response.setHeader(HttpHeaders.CACHE_CONTROL,
                    CacheControl.maxAge(60, TimeUnit.SECONDS).cachePublic().mustRevalidate().getHeaderValue());
        }
        return true;
    }

    private int parse(String s) {
        try {
            int v = Integer.parseInt(s);
            if (v == 1 || v == 2) return v;
        } catch (NumberFormatException ignored) {
            // traité ci-dessous
        }
        throw new ApiException(HttpStatus.BAD_REQUEST, "PARAMS_NOT_VALID", "error.version.invalid", s);
    }
}
