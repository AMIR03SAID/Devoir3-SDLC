package inpt.master.data.ai.modelregistry.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

public record ModelFull(String id, String name, String description, String framework, String version,
                        String artifactUrl, Long downloads, List<String> tags, String publishDate,
                        UserPreview owner,
                        @JsonProperty("_links") @JsonInclude(JsonInclude.Include.NON_NULL) Map<String, Link> links) {}
