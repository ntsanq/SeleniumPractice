package enrich_exercises.utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import enrich_exercises.models.User;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;

public class TestDataLoader {
    private static final ObjectMapper objectMapper = new ObjectMapper();

    public static List<User> loadUsers(String fileName) {
        try (InputStream inputStream = TestDataLoader.class
                .getClassLoader()
                .getResourceAsStream("testdata/" + fileName)) {

            if (inputStream == null) {
                throw new RuntimeException("❌ Test data file not found in resources: " + fileName);
            }

            return objectMapper.readValue(inputStream, new TypeReference<>() {
            });
        } catch (IOException e) {
            throw new RuntimeException("❌ Failed to parse test data from " + fileName, e);
        }
    }


    public static Map<String, String> loadLoginData(String fileName) {
        try (InputStream inputStream = TestDataLoader.class
                .getClassLoader()
                .getResourceAsStream("testdata/" + fileName)) {

            if (inputStream == null) {
                throw new RuntimeException("❌ Login data file not found in resources: " + fileName);
            }

            return objectMapper.readValue(inputStream, new TypeReference<>() {});
        } catch (IOException e) {
            throw new RuntimeException("❌ Failed to parse login data from " + fileName, e);
        }
    }
}
