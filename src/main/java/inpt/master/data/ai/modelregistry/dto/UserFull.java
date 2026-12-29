package inpt.master.data.ai.modelregistry.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

public record UserFull(String id, String title, String firstName, String lastName, String email,
                       String organization, String dateOfBirth, String registerDate, String phone,
                       String picture, LocationDto location,
                       @JsonProperty("_links") @JsonInclude(JsonInclude.Include.NON_NULL) Map<String, Link> links) {}
