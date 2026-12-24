
package com.aquib.fintest.utils;

import com.aquib.fintest.testdata.UserData;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.List;

public class JsonReader {

    private static final ObjectMapper objectMapper = new ObjectMapper();

    private JsonReader() {
    }

    public static <T> T readJson(String fileName, TypeReference<T> typeReference) {

        try (InputStream inputStream = JsonReader.class
                .getClassLoader()
                .getResourceAsStream("testdata/" + fileName)) {

            if (inputStream == null) {
                throw new RuntimeException("JSON file not found: " + fileName);
            }

            return objectMapper.readValue(inputStream, typeReference);

        } catch (Exception e) {
            throw new RuntimeException("Failed to read JSON file: " + fileName, e);
        }
    }


    public static UserData getUserByUsername(String username) {

        List<UserData> users = readJson(
                "users.json",
                new TypeReference<List<UserData>>() {}
        );

        return users.stream()
                .filter(user -> user.getUsername().equals(username))
                .findFirst()
                .orElseThrow(() ->
                        new RuntimeException("User not found: " + username)
                );
    }

}
