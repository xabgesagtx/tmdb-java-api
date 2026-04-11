package com.github.xabgesagtx.tmdb.api;

import com.github.xabgesagtx.tmdb.api.external.ComplexTypeSpec;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.json.JsonMapper;

import java.io.File;

public class SpecReader {

    private final JsonMapper mapper;

    public SpecReader() {
        mapper = new SpecObjectMapperFactory().create();
    }

    public ComplexTypeSpec read(File file) throws JacksonException {
        return mapper.readValue(file, ComplexTypeSpec.class);
    }

}
