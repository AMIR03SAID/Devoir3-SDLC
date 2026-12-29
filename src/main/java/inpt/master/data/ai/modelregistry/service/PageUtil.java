package inpt.master.data.ai.modelregistry.service;

import inpt.master.data.ai.modelregistry.exception.ApiException;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

final class PageUtil {
    private PageUtil() {}

    /**
     * v1 : page+limit uniquement, tri par défaut.
     * v2 : page+limit OU offset+limit (offset multiple de limit), tri personnalisé (champs autorisés).
     */
    static Pageable of(ListParams lp, boolean v2, Set<String> allowedSort, Sort defaultSort) {
        int limit = lp.limit();
        if (limit < 1 || limit > 100) throw bad("error.page.invalid");
        Integer page = lp.page();
        Integer offset = v2 ? lp.offset() : null;
        if (page != null && offset != null) throw bad("error.page.exclusive");
        int p = 0;
        if (offset != null) {
            if (offset < 0 || offset % limit != 0) throw bad("error.offset.invalid");
            p = offset / limit;
        } else if (page != null) {
            if (page < 0) throw bad("error.page.invalid");
            p = page;
        }
        return PageRequest.of(p, limit, v2 ? sort(lp.sort(), allowedSort, defaultSort) : defaultSort);
    }

    /**
     * Accepte sort=name,asc et sort=a,desc&sort=b : Spring découpe les virgules, donc les mots asc/desc
     * sont interprétés comme le sens du champ qui précède.
     */
    private static Sort sort(List<String> tokens, Set<String> allowed, Sort defaultSort) {
        if (tokens == null || tokens.isEmpty()) return defaultSort;
        List<Sort.Order> orders = new ArrayList<>();
        String field = null;
        for (String raw : tokens) {
            String t = raw.trim();
            boolean asc = t.equalsIgnoreCase("asc");
            boolean desc = t.equalsIgnoreCase("desc");
            if (asc || desc) {
                if (field == null) throw badSort(t, allowed);
                orders.add(asc ? Sort.Order.asc(field) : Sort.Order.desc(field));
                field = null;
            } else {
                if (field != null) orders.add(Sort.Order.asc(field));
                if (!allowed.contains(t)) throw badSort(t, allowed);
                field = t;
            }
        }
        if (field != null) orders.add(Sort.Order.asc(field));
        return Sort.by(orders);
    }

    private static ApiException bad(String key) {
        return new ApiException(HttpStatus.BAD_REQUEST, "PARAMS_NOT_VALID", key);
    }

    private static ApiException badSort(String value, Set<String> allowed) {
        return new ApiException(HttpStatus.BAD_REQUEST, "PARAMS_NOT_VALID", "error.sort.invalid",
                value, String.join(", ", new TreeSet<>(allowed)));
    }
}
