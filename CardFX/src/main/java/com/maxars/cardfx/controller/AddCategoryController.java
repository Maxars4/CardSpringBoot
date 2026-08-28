package com.maxars.cardfx.controller;

import com.maxars.cardfx.App;
import com.maxars.cardfx.model.Category;
import com.maxars.cardfx.model.User;
import com.maxars.cardfx.retrofit.CategoryRepository;
import com.maxars.cardfx.retrofit.UserRepository;
import com.maxars.cardfx.util.Constants;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.util.prefs.Preferences;

public class AddCategoryController implements ControllerData<User> {
    @FXML
    public TextField nameTextField;
    private User user = new User();

    @Override
    public void initData(User data) {
        this.user = data;
    }

    @FXML
    public void addButton(ActionEvent actionEvent) {
        Preferences preferences = Preferences.userNodeForPackage(App.class);
        UserRepository userRepository = new UserRepository(preferences.get(Constants.PREFERENCE_TOKEN, null));
        CategoryRepository categoryRepository = new CategoryRepository(preferences.get(Constants.PREFERENCE_TOKEN, null));

        String name = this.nameTextField.getText();

        try {
            userRepository.get();
            categoryRepository.post(new Category(name), this.user.getId());

            App.showAlert("Info", "Категория добавлена", Alert.AlertType.INFORMATION);
        } catch (IllegalArgumentException e) {
            App.showAlert("Error", e.getMessage(), Alert.AlertType.ERROR);
        } catch (IOException e) {
            App.showAlert("Error", "Ошибка обращения к серверу", Alert.AlertType.ERROR);
        }

    }


}
