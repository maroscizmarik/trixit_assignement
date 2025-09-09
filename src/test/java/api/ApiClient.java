package api;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Map;
import java.util.Properties;

public class ApiClient {
    private final String baseUrl;
    private final Properties props;

    public ApiClient() throws IOException {
        props = new Properties();
        props.load(new FileInputStream("src/test/resources/config.properties"));
        baseUrl = props.getProperty("api.base.url");
    }

    public Response post(String endpoint, Map<String, Object> formParams, String token) {
        var request = RestAssured.given()
                .contentType("application/x-www-form-urlencoded");

        // ak je token, pridaj header
        if (token != null) {
            request.header("Authorization", "Bearer " + token);
        }

        // pridaj form params
        if (formParams != null) {
            request.formParams(formParams);
        }

        try {
            return request.post(baseUrl + endpoint).then().extract().response();
        } catch (Exception e) {
            System.out.println("Warning: Request failed or invalid response format: " + e.getMessage());
            return null;
        }
    }

    public Response login(String user) {
        String username = props.getProperty(user + ".username");
        String secret = props.getProperty(user + ".secret");
        String loginEndpoint = props.getProperty("api.login.endpoint");

        return post(loginEndpoint + "/" + username, Map.of("userSecret", secret), null);
    }

    public Response getClients(String token) {
        String clientsEndpoint = props.getProperty("api.clients.endpoint");
        return post(clientsEndpoint, null, token);
    }
}
