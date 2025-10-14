package com.example.fumblefrontend;

import javafx.animation.PauseTransition;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.util.Duration;

public class SigninController {

    @FXML private TextField emailField;
    @FXML private PasswordField passwordField;
    @FXML private Button submitButton;
    @FXML private Label statusLabel;

    private static final String MOCK_EMAIL = "test@example.com";
    private static final String MOCK_PASSWORD = "password";

    @FXML
    protected void onSigninButtonClick() {
        String email = emailField.getText();
        String password = passwordField.getText();

        if (email.isBlank() || password.isBlank()) {
            updateStatus("Email and password cannot be empty.", true);
            return;
        }

        submitButton.setDisable(true);
        updateStatus("Signing in...", false);

        PauseTransition delay = new PauseTransition(Duration.seconds(1.5));
        delay.setOnFinished(event -> {
            if (email.equals(MOCK_EMAIL) && password.equals(MOCK_PASSWORD)) {
                updateStatus("Login Successful!", false);
            } else {
                updateStatus("Login Failed: Invalid credentials.", true);
            }
            submitButton.setDisable(false);
        });
        delay.play();
    }

    private void updateStatus(String message, boolean isError) {
        statusLabel.setText(message);
        statusLabel.setStyle(isError ? "-fx-text-fill: red;" : "-fx-text-fill: green;");
    }
}