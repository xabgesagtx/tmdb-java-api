package com.github.xabgesagtx.tmdb.api;

import com.github.xabgesagtx.tmdb.api.external.ComplexTypeSpec;
import tools.jackson.core.JacksonException;
import tools.jackson.core.JsonParser;
import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.ValueDeserializer;
import tools.jackson.databind.json.JsonMapper;

public class ComplexTypeSpecDeserializer extends ValueDeserializer<ComplexTypeSpec> {

    private final JsonMapper jsonMapper;

    public ComplexTypeSpecDeserializer() {
        jsonMapper = new SpecObjectMapperFactory().create();
    }

    @Override
    public ComplexTypeSpec deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws JacksonException {
        String specJson = jsonParser.getValueAsString();
        if (specJson == null || specJson.isBlank()) {
            return null;
        } else {
            return jsonMapper.readValue(specJson, ComplexTypeSpec.class);
        }
    }

}
