package com.maxars.cardfx.controller;

import com.maxars.cardfx.App;
import com.maxars.cardfx.model.Card;
import com.maxars.cardfx.model.Category;
import com.maxars.cardfx.retrofit.CardRepository;
import com.maxars.cardfx.retrofit.CategoryRepository;
import com.maxars.cardfx.util.Constants;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.util.prefs.Preferences;

public class AddCardController implements ControllerData<Category> {
    @FXML
    public TextField questionTextField;
    @FXML
    public TextField answerTextField;
    private Category category = new Category();

    @Override
    public void initData(Category data) {
        this.category = data;
    }

    @FXML
    public void addButton(ActionEvent actionEvent) {
        Preferences preferences = Preferences.userNodeForPackage(App.class);
        CardRepository cardRepository = new CardRepository(preferences.get(Constants.PREFERENCE_TOKEN, null));

        String question = this.questionTextField.getText();
        String answer = this.answerTextField.getText();

        try {
            cardRepository.getByCategoryId(this.category.getId());
            cardRepository.post(new Card(question, answer), this.category.getId());

            App.showAlert("Info", "Карточка добавлена", Alert.AlertType.INFORMATION);
        } catch (IllegalArgumentException e) {
            App.showAlert("Error", e.getMessage(), Alert.AlertType.ERROR);
        } catch (IOException e) {
            App.showAlert("Error", "Ошибка обращения к серверу", Alert.AlertType.ERROR);
        }
    }


}
