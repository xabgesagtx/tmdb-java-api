package com.github.xabgesagtx.tmdb.api.external;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.fasterxml.jackson.annotation.Nulls;
import lombok.Data;

import java.util.List;
import java.util.Map;

// TODO: Find a way to make this class immutable (currently issues with Jackson custom serialisation)
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class ComplexTypeSpec {
    private Map<String, ComplexTypeSpec> properties;
    @JsonSetter(nulls = Nulls.AS_EMPTY)
    private List<String> type;
    @JsonProperty("$ref")
    private String ref;
    @JsonProperty("enum")
    @JsonSetter(nulls = Nulls.AS_EMPTY)
    private List<String> enumValues;
    private ComplexTypeSpec items;
    private String format;
    private List<String> required;
    private List<ComplexTypeSpec> oneOf;
    private String description;

}
