package utils;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class UserGenerator {
    private static final String API_BASE_URL = "https://qa-stellarburgers.education-services.ru/api";
    private static final String TEST_USER_EMAIL_PREFIX = "test-user-";
    private static final String TEST_USER_EMAIL_DOMAIN = "@yandex.ru";
    private static final String TEST_USER_PASSWORD = "password123";
    private static final String TEST_USER_NAME_PREFIX = "TestUser";

    public static TestUser createTestUser() {
        String timestamp = String.valueOf(System.currentTimeMillis());
        TestUser user = new TestUser(
                TEST_USER_NAME_PREFIX + timestamp,
                TEST_USER_EMAIL_PREFIX + timestamp + TEST_USER_EMAIL_DOMAIN,
                TEST_USER_PASSWORD
        );

        registerUserViaApi(user);
        return user;
    }

    private static void registerUserViaApi(TestUser user) {
        RestAssured.given()
                .contentType(ContentType.JSON)
                .body(user)
                .post(API_BASE_URL + "/auth/register")
                .then()
                .statusCode(200);
    }

    public static void deleteUser(TestUser user) {
        String accessToken = getAccessToken(user);
        if (accessToken != null && !accessToken.isEmpty()) {
            RestAssured.given()
                    .header("Authorization", accessToken)
                    .delete(API_BASE_URL + "/auth/user");
        }
    }

    private static String getAccessToken(TestUser user) {
        Response response = RestAssured.given()
                .contentType(ContentType.JSON)
                .body(user)
                .post(API_BASE_URL + "/auth/login");

        return response.jsonPath().getString("accessToken");
    }

    public static class TestUser {
        private String name;
        private String email;
        private String password;

        public TestUser(String name, String email, String password) {
            this.name = name;
            this.email = email;
            this.password = password;
        }

        public String getName() {
            return name;
        }

        public String getEmail() {
            return email;
        }

        public String getPassword() {
            return password;
        }
    }
}