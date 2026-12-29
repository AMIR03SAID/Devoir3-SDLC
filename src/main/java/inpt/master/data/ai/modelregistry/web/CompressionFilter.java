package inpt.master.data.ai.modelregistry.web;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.util.ContentCachingResponseWrapper;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.GZIPOutputStream;

/**
 * Compression des réponses GET /api/** avec deux algorithmes : gzip et deflate.
 * Le client exprime ses préférences avec Accept-Encoding et des coefficients q (ex. "deflate;q=1.0, gzip;q=0.5").
 * Ce filtre est le plus externe : l'ETag est donc calculé sur le contenu non compressé.
 */
@Component
@Order(Ordered.HIGHEST_PRECEDENCE + 10)
public class CompressionFilter extends OncePerRequestFilter {

    private static final int MIN_SIZE = 128;
    private static final List<String> ALGORITHMS = List.of("gzip", "deflate"); // ordre de préférence du serveur en cas d'égalité

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        String m = request.getMethod();
        boolean get = "GET".equals(m) || "HEAD".equals(m);
        return !get || !request.getRequestURI().startsWith(request.getContextPath() + "/api");
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {
        response.addHeader("Vary", "Accept-Encoding");
        String encoding = negotiate(request.getHeader("Accept-Encoding"));
        if (encoding == null) {
            chain.doFilter(request, response);
            return;
        }
        ContentCachingResponseWrapper wrapper = new ContentCachingResponseWrapper(response);
        chain.doFilter(request, wrapper);
        byte[] body = wrapper.getContentAsByteArray();
        String type = wrapper.getContentType();
        if (wrapper.getStatus() == 200 && body.length >= MIN_SIZE && compressible(type)
                && !wrapper.containsHeader("Content-Encoding")) {
            byte[] out = compress(encoding, body);
            response.setHeader("Content-Encoding", encoding);
            response.setContentLength(out.length);
            response.getOutputStream().write(out);
        } else {
            wrapper.copyBodyToResponse();
        }
    }

    /** Choisit l'algorithme ayant le plus grand coefficient q > 0 ("*" = tous les autres). */
    static String negotiate(String header) {
        if (header == null || header.isBlank()) return null;
        Map<String, Double> q = new HashMap<>();
        for (String part : header.split(",")) {
            String[] p = part.trim().split(";");
            double v = 1.0;
            for (int i = 1; i < p.length; i++) {
                String s = p[i].trim();
                if (s.startsWith("q=")) {
                    try {
                        v = Double.parseDouble(s.substring(2));
                    } catch (NumberFormatException e) {
                        v = 0;
                    }
                }
            }
            q.put(p[0].trim().toLowerCase(), v);
        }
        String best = null;
        double bestQ = 0;
        for (String algo : ALGORITHMS) {
            double v = q.getOrDefault(algo, q.getOrDefault("*", 0.0));
            if (v > bestQ) {
                best = algo;
                bestQ = v;
            }
        }
        return best;
    }

    private static boolean compressible(String type) {
        if (type == null) return false;
        String t = type.toLowerCase();
        return t.contains("json") || t.contains("xml") || t.startsWith("text/");
    }

    private static byte[] compress(String algo, byte[] body) throws IOException {
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        try (var os = "gzip".equals(algo) ? new GZIPOutputStream(bos) : new DeflaterOutputStream(bos)) {
            os.write(body);
        }
        return bos.toByteArray();
    }
}
