package com.github.xabgesagtx.tmdb.api;

import com.github.xabgesagtx.tmdb.api.external.ApiSpec;
import com.github.xabgesagtx.tmdb.api.external.ComplexTypeSpec;
import tools.jackson.databind.json.JsonMapper;
import tools.jackson.databind.module.SimpleModule;

import java.io.File;
import java.io.IOException;

public class FullSpecReader {

    private final JsonMapper mapper;

    public FullSpecReader() {
        SimpleModule simpleModule = new SimpleModule();
        simpleModule.addDeserializer(ComplexTypeSpec.class, new ComplexTypeSpecDeserializer());
        mapper = JsonMapper.builder().findAndAddModules().addModule(simpleModule).build();
    }

    public ApiSpec read(File file) throws IOException {
        return mapper.readValue(file, ApiSpec.class);
    }

}
