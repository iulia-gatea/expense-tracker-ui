package org.example.expensetrackerui.controller;

import io.github.palexdev.materialfx.controls.MFXButton;
import io.github.palexdev.materialfx.controls.MFXPasswordField;
import io.github.palexdev.materialfx.controls.MFXTextField;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import org.example.expensetrackerui.model.AuthRequest;
import org.example.expensetrackerui.model.AuthResponse;
import org.example.expensetrackerui.service.AuthService;

import java.io.IOException;

public class SignupController {
    public MFXTextField fullNameField;
    public MFXTextField usernameField;
    public MFXPasswordField passwordField;
    public MFXButton submitButton;

    public void handleSignup(ActionEvent actionEvent) {
        AuthRequest authRequest = new AuthRequest();
        authRequest.setFullName(fullNameField.getText());
        authRequest.setUsername(usernameField.getText());
        authRequest.setPassword(passwordField.getText());

        Stage stage = (Stage) submitButton.getScene().getWindow();
        AuthService.signup(authRequest, stage);
    }

    public void handleLogin(MouseEvent mouseEvent) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/expensetrackerui/views/LoginScreen.fxml"));

            Stage stage = (Stage) ((Node) mouseEvent.getSource()).getScene().getWindow() ;

            Scene scene = new Scene(loader.load());
            scene.getStylesheets().add(getClass().getResource("/org/example/expensetrackerui/css/style.css").toExternalForm());

            stage.setScene(scene);
            stage.show();
        } catch(IOException e) {
            e.printStackTrace();
        }
    }
}
