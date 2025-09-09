package api;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import utils.ScenarioContext;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class ClientSteps {

    private Response response;
    private final ApiClient apiClient;

    public ClientSteps() throws IOException {
        apiClient = new ApiClient();
    }

    @When("Request to fetch client information is sent")
    public void sendRequestToFetchClientInformation() {
        String token = (String) ScenarioContext.getInstance().get("authToken");

        response = apiClient.getClients(token);
    }

    @Then("Response contains client products")
    public void responseContainsClientProducts() {
        List<Map<String, Object>> clients = response.jsonPath().getList("$");
        assertNotNull(clients, "Client list should not be null");

        for (Map<String, Object> client : clients) {
            List<Map<String, Object>> products = (List<Map<String, Object>>) client.get("products");
            int productCount = products != null ? products.size() : 0;
            System.out.println("Client " + client.get("name") + " has " + productCount + " products.");
        }
    }
}
