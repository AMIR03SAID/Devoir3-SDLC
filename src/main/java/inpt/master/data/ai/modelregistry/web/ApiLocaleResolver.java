package inpt.master.data.ai.modelregistry.web;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.servlet.LocaleResolver;

import java.util.List;
import java.util.Locale;

/** Langue : paramètre ?lang=fr|en, sinon en-tête Accept-Language (avec coefficients q), sinon anglais. */
public class ApiLocaleResolver implements LocaleResolver {

    private static final List<Locale> SUPPORTED = List.of(Locale.FRENCH, Locale.ENGLISH);

    @Override
    public Locale resolveLocale(HttpServletRequest request) {
        String lang = request.getParameter("lang");
        if (lang != null) {
            for (Locale l : SUPPORTED) {
                if (l.getLanguage().equalsIgnoreCase(lang.trim())) return l;
            }
        }
        String header = request.getHeader("Accept-Language");
        if (header != null && !header.isBlank()) {
            try {
                Locale match = Locale.lookup(Locale.LanguageRange.parse(header), SUPPORTED);
                if (match != null) return match;
            } catch (IllegalArgumentException ignored) {
                // en-tête invalide : langue par défaut
            }
        }
        return Locale.ENGLISH;
    }

    @Override
    public void setLocale(HttpServletRequest request, HttpServletResponse response, Locale locale) {
        throw new UnsupportedOperationException("La langue est déterminée par la requête (lang / Accept-Language)");
    }
}
