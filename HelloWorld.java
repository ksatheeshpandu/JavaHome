import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Base64;

public class CreateJiraTicket {

    public static void main(String[] args) throws Exception {
        String jiraUrl = "https://atlassian.net";
        String email = "your-email@example.com";
        String apiToken = "your-api-token";

        // Encode credentials for Basic Auth
        String auth = email + ":" + apiToken;
        String encodedAuth = Base64.getEncoder().encodeToString(auth.getBytes());

        // JSON payload with required fields: project, summary, and issuetype
        String jsonPayload = """
            {
              "fields": {
                "project": {
                  "key": "PROJ"
                },
                "summary": "Ticket created via Java",
                "description": "Detailed description of the issue.",
                "issuetype": {
                  "name": "Bug"
                }
              }
            }
            """;

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(jiraUrl))
                .header("Authorization", "Basic " + encodedAuth)
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(jsonPayload))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        System.out.println("Status Code: " + response.statusCode());
        System.out.println("Response Body: " + response.body());
    }
}
