package org.example.expensetrackerui.utils;

import com.google.gson.Gson;
import org.example.expensetrackerui.exceptions.AuthenticationException;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class HttpClientUtil {
    public static final HttpClient client = HttpClient.newBuilder().build();
    private static final Gson gson = new Gson();
    private static final String BASE_URL = "http://localhost:8080";

    public static HttpResponse<String> sendGetRequest(String url, String token) {
        // This method will be used for sending GET requests like fetching expenses.
        return null;
    }

    public static HttpResponse<String> sendPostRequest(String url, String jsonBody) throws IOException, InterruptedException {
        HttpRequest httpRequest = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + url))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                .build();

        return client.send(httpRequest, HttpResponse
                .BodyHandlers.ofString());

    }

    public static String sendGetRequestWithToken(String url, String token) throws IOException, InterruptedException, AuthenticationException {
        HttpRequest httpRequest = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + url))
                .header("Authorization", "Bearer " + token)  // Pass the token in the "Authorization" header
                .GET()
                .build();

        // Send the request and handle the response
        HttpResponse<String> response = client.send(httpRequest, HttpResponse.BodyHandlers.ofString());

        // If the response status code is 403, throw the custom AuthenticationException
        if (response.statusCode() == 403) {
            throw new AuthenticationException("Session has expired. Please log in again.");
        }

        // Check if the response status is 200 (OK) and return the response body
        if (response.statusCode() == 200) {
            return response.body();
        } else {
            // Throw an error if the request was unsuccessful
            throw new IOException("Failed to fetch data: " + response.statusCode());
        }
    }

    public static String sendPostRequestWithToken(String url, String token, String jsonBody) throws IOException, InterruptedException, AuthenticationException {
        HttpRequest httpRequest = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + url))
                .header("Authorization", "Bearer " + token)  // Pass the token in the "Authorization" header
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                .build();

        // Send the request and handle the response
        HttpResponse<String> response = client.send(httpRequest, HttpResponse.BodyHandlers.ofString());

        // If the response status code is 403, throw the custom AuthenticationException
        if (response.statusCode() == 403) {
            throw new AuthenticationException("Session has expired. Please log in again.");
        }

        // Check if the response status is 200 (OK) and return the response body
        if (response.statusCode() == 200 || response.statusCode() == 201){
            return response.body();
        } else {
            // Throw an error if the request was unsuccessful
            throw new IOException("Failed to fetch data: " + response.statusCode());
        }
    }

    // Method to send PUT request with Authorization token
    public static void sendPutRequestWithToken(String path, String token, String jsonBody) throws IOException, InterruptedException, AuthenticationException {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + path))
                .header("Authorization", "Bearer " + token)  // Add Bearer token
                .header("Content-Type", "application/json")
                .PUT(HttpRequest.BodyPublishers.ofString(jsonBody))  // Send the JSON body with PUT
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        // If the response status code is 403, throw the custom AuthenticationException
        if (response.statusCode() == 403) {
            throw new AuthenticationException("Session has expired. Please log in again.");
        }

        if (response.statusCode() == 200) {
            System.out.println("Expense updated successfully.");
        } else {
            throw new IOException("Failed to update data: " + response.statusCode());
        }
    }

    // Method to send DELETE request with Authorization token
    public static void sendDeleteRequestWithToken(String path, String token) throws IOException, InterruptedException, AuthenticationException {

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + path))
                .header("Authorization", "Bearer " + token)  // Add Bearer token
                .DELETE()  // DELETE request method
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        // If the response status code is 403, throw the custom AuthenticationException
        if (response.statusCode() == 403) {
            throw new AuthenticationException("Session has expired. Please log in again.");
        }

        if (response.statusCode() != 204) {
            throw new IOException("Failed to delete data: " + response.statusCode());
        }
    }
}
