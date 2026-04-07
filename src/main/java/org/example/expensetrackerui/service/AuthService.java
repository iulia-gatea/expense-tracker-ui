package org.example.expensetrackerui.service;

import com.google.gson.Gson;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.expensetrackerui.model.AuthRequest;
import org.example.expensetrackerui.model.AuthResponse;
import org.example.expensetrackerui.utils.HttpClientUtil;
import org.example.expensetrackerui.utils.JwtStorageUtil;

import java.io.IOException;
import java.net.http.HttpResponse;

public class AuthService {

    private static final Gson gson = new Gson();

    public static void signup(AuthRequest authRequest, Stage stage) {
        new Thread(() -> {
            try {
                String url = "/signup";
                String jsonBody = gson.toJson(authRequest);
                HttpResponse<String> response = HttpClientUtil.sendPostRequest(url, jsonBody);
                AuthResponse authResponse = gson.fromJson(response.body(), AuthResponse.class);
                if("success".equals(authResponse.getMessage())) {
                    JwtStorageUtil.saveJwtToken(authResponse.getToken());
                    Platform.runLater(() -> {
                        try {
                            navigateToLoadingScreen(stage);
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                    });
                } else {
                    System.out.println(authResponse.getMessage());
                }

            } catch (IOException |InterruptedException e) {
                e.printStackTrace();
            }
        }).start();
    }

    public static void login(AuthRequest authRequest, Stage stage) {
        new Thread(() -> {
            try {
                String url = "/login";
                String jsonBody = gson.toJson(authRequest);
                HttpResponse<String> response = HttpClientUtil.sendPostRequest(url, jsonBody);
                AuthResponse authResponse = gson.fromJson(response.body(), AuthResponse.class);
                if("Success".equals(authResponse.getMessage())) {
                    JwtStorageUtil.saveJwtToken(authResponse.getToken());
                    Platform.runLater(() -> {
                        try {
                            navigateToMainScreen(stage);
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                    });
                } else {
                    System.out.println(authResponse.getMessage());
                }

            } catch (IOException |InterruptedException e) {
                e.printStackTrace();
            }
        }).start();
    }

    private static void navigateToLoadingScreen(Stage stage) throws IOException  {
        FXMLLoader loader = new FXMLLoader(AuthService.class.getResource("/org/example/expensetrackerui/views/LoadingScreen.fxml"));

        Scene scene = new Scene(loader.load());
        scene.getStylesheets().add(AuthService.class.getResource("/org/example/expensetrackerui/css/style.css").toExternalForm());

        stage.setScene(scene);
        stage.show();
    }

    private static void navigateToMainScreen(Stage stage) throws IOException{
        try {
            FXMLLoader loader = new FXMLLoader(AuthService.class.getResource("/org/example/expensetrackerui/views/MainScreen.fxml"));
            Scene scene = new Scene(loader.load());
            scene.getStylesheets().add(AuthService.class.getResource("/org/example/expensetrackerui/css/main_screen.css").toExternalForm());
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
//            showAlert(Alert.AlertType.ERROR, "Loading Error", "Could not load the MainScreen.");
        }
    }
}
