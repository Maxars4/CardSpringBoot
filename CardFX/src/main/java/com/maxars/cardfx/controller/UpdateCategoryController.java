package com.maxars.cardfx.controller;

import com.maxars.cardfx.App;
import com.maxars.cardfx.model.Category;
import com.maxars.cardfx.retrofit.CategoryRepository;
import com.maxars.cardfx.retrofit.UserRepository;
import com.maxars.cardfx.util.Constants;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.util.prefs.Preferences;

public class UpdateCategoryController implements ControllerData<Category> {
    @FXML
    public TextField nameTextField;
    private Category category;

    @Override
    public void initData(Category data) {
        this.category = data;
        this.nameTextField.setText(data.getName());
    }

    @FXML
    public void updateButton(ActionEvent actionEvent) {
        Preferences preferences = Preferences.userNodeForPackage(App.class);
        UserRepository userRepository = new UserRepository(preferences.get(Constants.PREFERENCE_TOKEN, null));
        CategoryRepository categoryRepository = new CategoryRepository(preferences.get(Constants.PREFERENCE_TOKEN, null));

        String name = this.nameTextField.getText();
        if (name.isEmpty()) {
            App.showAlert("Error", "Введите название", Alert.AlertType.ERROR);
            return;
        }

        try {
            userRepository.get();
            categoryRepository.get(this.category.getId());
            categoryRepository.put(new Category(this.category.getId(), name, this.category.getUser()));

            App.showAlert("Info", "Категория обновлена", Alert.AlertType.INFORMATION);
        } catch (IllegalArgumentException e) {
            App.showAlert("Error", e.getMessage(), Alert.AlertType.ERROR);
        } catch (IOException e) {
            App.showAlert("Error", "Ошибка обращения к серверу", Alert.AlertType.ERROR);
        }

    }


}
