package com.maxars.cardfx.controller;

import com.maxars.cardfx.App;
import com.maxars.cardfx.model.Card;
import com.maxars.cardfx.model.Category;
import com.maxars.cardfx.retrofit.CardRepository;
import com.maxars.cardfx.util.Constants;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableRow;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.prefs.Preferences;

public class CardController implements ControllerData<Category> {
    @FXML
    public TableView<Card> cardTableView;
    @FXML
    public TableColumn<Card, Integer> idTableColumn;
    @FXML
    public TableColumn<Card, String> questionTableColumn;
    @FXML
    public TableColumn<Card, String> answerTableColumn;
    @FXML
    public TableColumn<Card, Integer> categoryIdTableColumn;
    @FXML
    public TableColumn<Card, LocalDate> creationDateTableColumn;
    private Category category = new Category();
    private CardRepository cardRepository;

    private Preferences preferences = Preferences.userNodeForPackage(App.class);

    @Override
    public void initData(Category data) {
        this.cardRepository = new CardRepository(preferences.get(Constants.PREFERENCE_TOKEN, null));

        this.category = data;

        this.idTableColumn.setCellValueFactory(new PropertyValueFactory<Card, Integer>("id"));
        this.questionTableColumn.setCellValueFactory(new PropertyValueFactory<Card, String>("question"));
        this.answerTableColumn.setCellValueFactory(new PropertyValueFactory<Card, String>("answer"));
        this.categoryIdTableColumn.setCellValueFactory(e -> {
            Category c = e.getValue().getCategory();
            return new ReadOnlyObjectWrapper<>(c.getId());
        });
        this.creationDateTableColumn.setCellValueFactory(new PropertyValueFactory<Card, LocalDate>("creationDate"));

        try {
            List<Card> list = this.cardRepository.getByCategoryId(this.category.getId());

            if (list != null) {
                this.cardTableView.setItems(FXCollections.observableList(list));

                this.cardTableView.setRowFactory(s -> {
                    TableRow<Card> row = new TableRow<>();

                    row.setOnMouseClicked(event -> {
                        if (event.getClickCount() == 2 && !row.isEmpty()) {
                            Card card = row.getItem();

                            try {
                                App.openWindowAndWait("updateCard.fxml", "Update card", card);
                                initData(this.category);
                            } catch (IOException e) {
                                App.showAlert("Error", "Ошибка обращения к серверу", Alert.AlertType.ERROR);
                            }
                        }
                    });
                    return row;
                });
            }
            else {
                this.cardTableView.setItems(FXCollections.observableList(new ArrayList<>()));
            }
        } catch (IllegalArgumentException e) {
            App.showAlert("Error", e.getMessage(), Alert.AlertType.ERROR);
        } catch (IOException e) {
            App.showAlert("Error", "Ошибка обращения к серверу", Alert.AlertType.ERROR);
        }
    }
    public void addButton(ActionEvent actionEvent) throws IOException {
        App.openWindowAndWait("addCard.fxml", "Add card", this.category);
        initData(this.category);
    }

    public void deleteButton(ActionEvent actionEvent) throws IOException {
        Card deletedCard = this.cardTableView.getSelectionModel().getSelectedItem();

        if (deletedCard == null) {
            App.showAlert("Error", "Выберите карточку", Alert.AlertType.ERROR);
            return;
        }

        this.cardRepository.delete(deletedCard.getId());

        App.showAlert("Info", "Карточка удалена", Alert.AlertType.INFORMATION);
        initData(this.category);
    }


}
