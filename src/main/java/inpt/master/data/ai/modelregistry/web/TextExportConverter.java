package inpt.master.data.ai.modelregistry.web;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.springframework.http.HttpInputMessage;
import org.springframework.http.HttpOutputMessage;
import org.springframework.http.MediaType;
import org.springframework.http.converter.AbstractHttpMessageConverter;

import java.io.IOException;
import java.lang.reflect.RecordComponent;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Représentations CSV (text/csv) et XML (application/xml) des réponses (records de l'API).
 * Le choix du format est fait par Spring à partir de l'en-tête Accept et de ses coefficients q.
 * Sans dépendance externe : l'objet est converti en arbre (Map/List/valeurs) par réflexion sur les records.
 */
public class TextExportConverter extends AbstractHttpMessageConverter<Object> {

    public static final MediaType CSV = new MediaType("text", "csv", StandardCharsets.UTF_8);

    public TextExportConverter() {
        super(CSV, MediaType.APPLICATION_XML);
    }

    @Override
    protected boolean supports(Class<?> clazz) { return clazz.isRecord(); }

    @Override
    public boolean canRead(Class<?> clazz, MediaType mediaType) { return false; }

    @Override
    protected Object readInternal(Class<?> clazz, HttpInputMessage inputMessage) {
        throw new UnsupportedOperationException("Lecture non supportée");
    }

    @Override
    protected void writeInternal(Object body, HttpOutputMessage out) throws IOException {
        MediaType ct = out.getHeaders().getContentType();
        Object tree = tree(body);
        String text = (ct != null && "xml".equalsIgnoreCase(ct.getSubtype())) ? xml(tree) : csv(tree);
        out.getBody().write(text.getBytes(StandardCharsets.UTF_8));
    }

    // ---------- objet -> arbre
    private static Object tree(Object o) {
        if (o == null) return null;
        if (o.getClass().isRecord()) {
            Map<String, Object> m = new LinkedHashMap<>();
            for (RecordComponent rc : o.getClass().getRecordComponents()) {
                try {
                    rc.getAccessor().setAccessible(true);
                    Object v = tree(rc.getAccessor().invoke(o));
                    if (v == null) continue;
                    JsonProperty jp = rc.getAccessor().getAnnotation(JsonProperty.class);
                    m.put(jp != null && !jp.value().isEmpty() ? jp.value() : rc.getName(), v);
                } catch (ReflectiveOperationException e) {
                    throw new IllegalStateException(e);
                }
            }
            return m;
        }
        if (o instanceof Collection<?> c) {
            List<Object> l = new ArrayList<>();
            for (Object x : c) l.add(tree(x));
            return l;
        }
        if (o instanceof Map<?, ?> mm) {
            Map<String, Object> m = new LinkedHashMap<>();
            mm.forEach((k, v) -> {
                Object t = tree(v);
                if (t != null) m.put(String.valueOf(k), t);
            });
            return m;
        }
        return o;
    }

    // ---------- CSV : une ligne par élément de "data" (ou une seule ligne), champs imbriqués aplatis (owner.id)
    @SuppressWarnings("unchecked")
    private static String csv(Object tree) {
        List<Object> rows = new ArrayList<>();
        if (tree instanceof Map<?, ?> m && m.get("data") instanceof List<?> data) rows.addAll(data);
        else rows.add(tree);
        List<Map<String, String>> flat = new ArrayList<>();
        Set<String> header = new LinkedHashSet<>();
        for (Object r : rows) {
            Map<String, String> f = new LinkedHashMap<>();
            if (r instanceof Map<?, ?> rm) flatten("", (Map<String, Object>) rm, f);
            else f.put("value", String.valueOf(r));
            header.addAll(f.keySet());
            flat.add(f);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(String.join(",", header.stream().map(TextExportConverter::cell).toList())).append("\r\n");
        for (Map<String, String> f : flat) {
            sb.append(String.join(",", header.stream().map(h -> cell(f.getOrDefault(h, ""))).toList())).append("\r\n");
        }
        return sb.toString();
    }

    @SuppressWarnings("unchecked")
    private static void flatten(String prefix, Map<String, Object> m, Map<String, String> out) {
        for (Map.Entry<String, Object> e : m.entrySet()) {
            if (e.getKey().startsWith("_")) continue; // liens hypermédia : non exportés en CSV
            String key = prefix.isEmpty() ? e.getKey() : prefix + "." + e.getKey();
            Object v = e.getValue();
            if (v instanceof Map<?, ?> sub) flatten(key, (Map<String, Object>) sub, out);
            else if (v instanceof List<?> l) out.put(key, String.join(";", l.stream().map(String::valueOf).toList()));
            else out.put(key, String.valueOf(v));
        }
    }

    private static String cell(String s) {
        if (s.contains(",") || s.contains("\"") || s.contains("\n") || s.contains("\r")) {
            return "\"" + s.replace("\"", "\"\"") + "\"";
        }
        return s;
    }

    // ---------- XML
    private static String xml(Object tree) {
        StringBuilder sb = new StringBuilder("<?xml version=\"1.0\" encoding=\"UTF-8\"?>");
        node(sb, "response", tree);
        return sb.toString();
    }

    private static void node(StringBuilder sb, String name, Object v) {
        if (v == null) return;
        sb.append('<').append(name).append('>');
        if (v instanceof Map<?, ?> m) m.forEach((k, x) -> node(sb, String.valueOf(k), x));
        else if (v instanceof Collection<?> c) for (Object x : c) node(sb, "item", x);
        else sb.append(escape(String.valueOf(v)));
        sb.append("</").append(name).append('>');
    }

    private static String escape(String s) {
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }
}
