package inpt.master.data.ai.modelregistry.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

public record EvaluationResponse(String id, String metric, Double value, String datasetName, String comment,
                                 UserPreview author, String model, String publishDate,
                                 @JsonProperty("_links") @JsonInclude(JsonInclude.Include.NON_NULL) Map<String, Link> links) {}
