
package com.aquib.fintest.utils;

import com.aquib.fintest.testdata.UserData;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.List;
import java.util.Map;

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

        Map<String, List<UserData>> data = readJson(
                "users.json",
                new TypeReference<Map<String, List<UserData>>>() {}
        );

        return data.get("users").stream()
                .filter(user -> username.equals(user.getUsername()))
                .findFirst()
                .orElseThrow(() ->
                        new RuntimeException("User not found: " + username)
                );
    }
}
