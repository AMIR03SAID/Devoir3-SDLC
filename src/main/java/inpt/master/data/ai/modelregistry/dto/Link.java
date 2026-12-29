package inpt.master.data.ai.modelregistry.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

/** Lien hypermédia (style HAL) : href, et méthode HTTP quand ce n'est pas un GET. */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Link(String href, String method, Boolean templated) {}
