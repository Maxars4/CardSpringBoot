package com.maxars.cardfx.controller;

import com.maxars.cardfx.App;
import com.maxars.cardfx.model.User;
import com.maxars.cardfx.retrofit.UserRepository;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;

import java.io.IOException;

public class RegistrationController {
    @FXML
    public TextField nameTextField;
    @FXML
    public TextField passwordTextField;
    @FXML
    public TextField loginTextField;

    @FXML
    public void registrationButton(ActionEvent actionEvent) {
        UserRepository userRepository = new UserRepository();

        String name = this.nameTextField.getText();
        String login = this.loginTextField.getText();
        String password = this.passwordTextField.getText();
        User user = new User(login, password, name);

        try {
            userRepository.post(user);

            App.showAlert("Info", "Регистрация успешна", Alert.AlertType.INFORMATION);
            App.closeWindow(actionEvent);
        } catch (IllegalArgumentException e) {
            App.showAlert("Error", e.getMessage(), Alert.AlertType.ERROR);
        } catch (IOException e) {
            App.showAlert("Error", e.getMessage(), Alert.AlertType.ERROR);
        }
    }
}
