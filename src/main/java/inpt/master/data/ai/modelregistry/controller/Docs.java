package inpt.master.data.ai.modelregistry.controller;

/** Textes de documentation Swagger partagés par les contrôleurs. */
final class Docs {
    private Docs() {}
    static final String PAGE = "Numéro de page (à partir de 0). Exclusif avec offset.";
    static final String LIMIT = "Taille de page, entre 1 et 100 (défaut 10).";
    static final String OFFSET = "Décalage (multiple de limit). Exclusif avec page. v2 uniquement.";
    static final String SORT = "Tri : champ,asc|desc (répétable, ex. sort=name,asc&sort=downloads,desc). v2 uniquement. Champs : ";
    static final String LIST = "Liste paginée. Pagination : page+limit ou offset+limit (v2). "
            + "Formats : JSON, CSV, XML (en-tête Accept avec coefficients q). Réponse v2 avec liens HATEOAS et en-tête Link.";
}
