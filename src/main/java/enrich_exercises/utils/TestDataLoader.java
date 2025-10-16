package enrich_exercises.utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import enrich_exercises.models.ContactUsData;
import enrich_exercises.models.PaymentData;
import enrich_exercises.models.UserLoginData;
import enrich_exercises.models.UserRegisterData;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public class TestDataLoader { // Todo: duplicated works in the functions
    private static final ObjectMapper objectMapper = new ObjectMapper();

    public static List<UserRegisterData> loadUserRegistrationData(String fileName) {
        try (InputStream inputStream = TestDataLoader.class
                .getClassLoader()
                .getResourceAsStream("testdata/" + fileName)) {

            if (inputStream == null) {
                throw new RuntimeException("❌ Test data file not found in resources: " + fileName);
            }

            return objectMapper.readValue(inputStream, new TypeReference<List<UserRegisterData>>() {
            });
        } catch (IOException e) {
            throw new RuntimeException("❌ Failed to parse test data from " + fileName, e);
        }
    }


    public static List<UserLoginData> loadUserLoginData(String fileName) {
        try (InputStream inputStream = TestDataLoader.class
                .getClassLoader()
                .getResourceAsStream("testdata/" + fileName)) {

            if (inputStream == null) {
                throw new RuntimeException("❌ Login users file not found: " + fileName);
            }

            return objectMapper.readValue(inputStream, new TypeReference<List<UserLoginData>>() {});
        } catch (IOException e) {
            throw new RuntimeException("❌ Failed to parse login users from " + fileName, e);
        }
    }

    public static List<ContactUsData> loadContactUsData(String fileName) {
        try (InputStream inputStream = TestDataLoader.class
                .getClassLoader()
                .getResourceAsStream("testdata/" + fileName)) {

            if (inputStream == null) {
                throw new RuntimeException("❌ Test data file not found in resources: " + fileName);
            }

            return objectMapper.readValue(inputStream, new TypeReference<List<ContactUsData>>() {});

        } catch (IOException e) {
            throw new RuntimeException("❌ Failed to parse test data from " + fileName, e);
        }
    }

    public static List<PaymentData> loadPaymentData(String fileName) {
        try (InputStream inputStream = TestDataLoader.class
                .getClassLoader()
                .getResourceAsStream("testdata/" + fileName)) {

            if (inputStream == null) {
                throw new RuntimeException("❌ Test data file not found in resources: " + fileName);
            }

            return objectMapper.readValue(inputStream, new TypeReference<List<PaymentData>>() {});

        } catch (IOException e) {
            throw new RuntimeException("❌ Failed to parse test data from " + fileName, e);
        }
    }

}
