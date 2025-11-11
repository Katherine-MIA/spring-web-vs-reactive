package com.example.e2e.test.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.util.JSONPObject;
import org.apache.tomcat.util.http.fileupload.IOUtils;
import org.skyscreamer.jsonassert.JSONParser;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;

public class JsonConverter {

    public String asJsonString(final Object obj){
        try{
            return new ObjectMapper().writeValueAsString(obj);
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    public <T> T asObject(Class<T> obj, String filepath) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        InputStream stream = obj.getResourceAsStream(filepath);
        return mapper.readValue(new FileReader(filepath), obj);
    }
}
