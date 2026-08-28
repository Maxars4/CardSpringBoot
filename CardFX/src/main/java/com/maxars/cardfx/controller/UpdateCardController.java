package com.maxars.cardfx.controller;

import com.maxars.cardfx.App;
import com.maxars.cardfx.model.Card;
import com.maxars.cardfx.retrofit.CardRepository;
import com.maxars.cardfx.retrofit.CategoryRepository;
import com.maxars.cardfx.retrofit.UserRepository;
import com.maxars.cardfx.util.Constants;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.time.LocalDate;
import java.util.prefs.Preferences;

public class UpdateCardController implements ControllerData<Card> {
    @FXML
    public TextField questionTextField;
    @FXML
    public TextField answerTextField;

    private Card card = new Card();
    @Override
    public void initData(Card data) {
        this.card = data;
        this.questionTextField.setText(data.getQuestion());
        this.answerTextField.setText(data.getAnswer());
    }
    @FXML
    public void updateButton(ActionEvent actionEvent) {
        Preferences preferences = Preferences.userNodeForPackage(App.class);
        CardRepository cardRepository = new CardRepository(preferences.get(Constants.PREFERENCE_TOKEN, null));

        String question = this.questionTextField.getText();
        if (question.isEmpty()) {
            App.showAlert("Error", "Введите вопрос", Alert.AlertType.ERROR);
            return;
        }

        String answer = this.answerTextField.getText();
        if (answer.isEmpty()) {
            App.showAlert("Error", "Введите ответ", Alert.AlertType.ERROR);
            return;
        }

        try {
            cardRepository.get(this.card.getCategory().getId());
            cardRepository.get(this.card.getId());
            cardRepository.put(new Card(this.card.getId(), question, answer, this.card.getCategory(), LocalDate.now()));

            App.showAlert("Info", "Карточка обновлена", Alert.AlertType.INFORMATION);
        } catch (IllegalArgumentException e) {
            App.showAlert("Error", e.getMessage(), Alert.AlertType.ERROR);
        } catch (IOException e) {
            App.showAlert("Error", "Ошибка обращения к серверу", Alert.AlertType.ERROR);
        }
    }
}
