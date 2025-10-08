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

            return objectMapper.readValue(inputStream, new TypeReference<List<User>>() {
            });
        } catch (IOException e) {
            throw new RuntimeException("❌ Failed to parse test data from " + fileName, e);
        }
    }


    public static List<Map<String, String>> loadLoginUsers(String fileName) {
        try (InputStream inputStream = TestDataLoader.class
                .getClassLoader()
                .getResourceAsStream("testdata/" + fileName)) {

            if (inputStream == null) {
                throw new RuntimeException("❌ Login users file not found: " + fileName);
            }

            return objectMapper.readValue(inputStream, new TypeReference<List<Map<String, String>>>() {});
        } catch (IOException e) {
            throw new RuntimeException("❌ Failed to parse login users from " + fileName, e);
        }
    }

    public static List<Map<String, String>> loadContactFormData(String fileName) {
        try (InputStream inputStream = TestDataLoader.class
                .getClassLoader()
                .getResourceAsStream("testdata/" + fileName)) {

            if (inputStream == null) {
                throw new RuntimeException("❌ Test data file not found in resources: " + fileName);
            }

            return objectMapper.readValue(inputStream, new TypeReference<List<Map<String, String>>>() {});

        } catch (IOException e) {
            throw new RuntimeException("❌ Failed to parse test data from " + fileName, e);
        }
    }

}
