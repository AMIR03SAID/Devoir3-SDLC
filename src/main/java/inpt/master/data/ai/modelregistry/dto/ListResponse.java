package inpt.master.data.ai.modelregistry.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

public record ListResponse<T>(List<T> data, long total, int page, int limit, @JsonProperty("_links") @JsonInclude(JsonInclude.Include.NON_NULL) Map<String, Link> links) {}
