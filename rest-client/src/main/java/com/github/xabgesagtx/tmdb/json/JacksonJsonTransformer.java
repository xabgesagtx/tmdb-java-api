package com.github.xabgesagtx.tmdb.json;


import tools.jackson.core.JacksonException;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.PropertyNamingStrategies;
import tools.jackson.databind.json.JsonMapper;

public class JacksonJsonTransformer implements JsonTransformer {

    private final JsonMapper mapper;

    public JacksonJsonTransformer() {
        mapper = JsonMapper.builder()
                .findAndAddModules()
                .propertyNamingStrategy(PropertyNamingStrategies.SNAKE_CASE)
                .build();
    }

    @Override
    public <T> T readValue(String body, TypeReference<T> typeReference) throws JsonTransformingException {
        try {
            return mapper.readValue(body, typeReference);
        } catch (JacksonException e) {
            throw new JsonTransformingException("Failed to read body", e);
        }
    }

    @Override
    public String writeAsString(Object object) throws JsonTransformingException {
        try {
            return mapper.writeValueAsString(object);
        } catch (JacksonException e) {
            throw new JsonTransformingException("Failed to read body", e);
        }
    }
}
