package com.maxars.cardfx.controller;

import com.maxars.cardfx.App;
import com.maxars.cardfx.model.User;
import com.maxars.cardfx.retrofit.UserRepository;
import com.maxars.cardfx.util.Constants;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwts;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;

import io.jsonwebtoken.Claims;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.prefs.Preferences;

public class AuthorizationController {
    @FXML
    public TextField loginTextField;
    @FXML
    public TextField passwordTextField;

    @FXML
    public void enterButton(ActionEvent actionEvent) {
        Preferences preferences = Preferences.userNodeForPackage(App.class);

        String login = this.loginTextField.getText();
        if (login.isEmpty()) {
            App.showAlert("Error", "Введите логин", Alert.AlertType.ERROR);
            return;
        }

        String password = this.passwordTextField.getText();
        if (password.isEmpty()) {
            App.showAlert("Error", "Введите пароль", Alert.AlertType.ERROR);
            return;
        }

        try {
            UserRepository userRepository = new UserRepository();
            String token = userRepository.login(login, password);

            preferences.put(Constants.PREFERENCE_LOGIN, login);
            preferences.put(Constants.PREFERENCE_TOKEN, token);

            App.openWindow("main.fxml", "Main", null);
            App.closeWindow(actionEvent);
        } catch (IllegalArgumentException e) {
            App.showAlert("Error", e.getMessage(), Alert.AlertType.ERROR);
        } catch (IOException e) {
            App.showAlert("Error", "Ошибка обращения к серверу", Alert.AlertType.ERROR);
        }


    }

    @FXML
    public void registrationButton(ActionEvent actionEvent) throws IOException {
        App.openWindowAndWait("registration.fxml", "Registration", null);
    }
}
