package com.maxars.cardfx.controller;

import com.maxars.cardfx.App;
import com.maxars.cardfx.model.Category;
import com.maxars.cardfx.model.User;
import com.maxars.cardfx.retrofit.CategoryRepository;
import com.maxars.cardfx.retrofit.UserRepository;
import com.maxars.cardfx.util.Constants;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.prefs.Preferences;

public class MainController{
    @FXML
    public TableView<Category> categoryTableView;

    @FXML
    public TableColumn<Category, Integer> idTableColumn;

    @FXML
    public TableColumn<Category, String> nameTableColumn;

    @FXML
    public TableColumn<Category, Integer> userIdTableColumn;

    @FXML
    public Label userLabel;

    private UserRepository userRepository;

    private CategoryRepository categoryRepository;

    private Preferences preferences = Preferences.userNodeForPackage(App.class);

    private User user;

    public void initialize(){
        try {
            this.userRepository = new UserRepository(preferences.get(Constants.PREFERENCE_TOKEN, null));
            this.categoryRepository = new CategoryRepository(preferences.get(Constants.PREFERENCE_TOKEN, null));

            this.user = this.userRepository.get();

            this.userLabel.setText("Здравствуйте " + this.user.getName());

            this.idTableColumn.setCellValueFactory(new PropertyValueFactory<Category, Integer>("id"));
            this.nameTableColumn.setCellValueFactory(new PropertyValueFactory<Category, String>("name"));
            this.userIdTableColumn.setCellValueFactory(e -> {
                User u = e.getValue().getUser();
                return new ReadOnlyObjectWrapper<Integer>(u.getId());
            });

            List<Category> list = this.categoryRepository.getAll();

            if (list != null) {
                this.categoryTableView.setItems(FXCollections.observableList(list));

                this.categoryTableView.setRowFactory(s -> {
                    TableRow<Category> row = new TableRow<>();

                    row.setOnMouseClicked(event -> {
                        if (event.getClickCount() == 2 && !row.isEmpty()) {
                            Category category = row.getItem();

                            try {
                                App.openWindow("card.fxml", "Cards", category);
                            } catch (IOException e) {
                                App.showAlert("Error", "Ошибка обращения к серверу", Alert.AlertType.ERROR);
                            }
                        }
                    });
                    return row;
                });
            } else {
                this.categoryTableView.setItems(FXCollections.observableList(new ArrayList<>()));
            }
        } catch (IllegalArgumentException e) {
            App.showAlert("Error", e.getMessage(), Alert.AlertType.ERROR);
        } catch (IOException e) {
            App.showAlert("Error", "Ошибка обращения к серверу", Alert.AlertType.ERROR);
        }

    }

    @FXML
    public void addButton(ActionEvent actionEvent) throws IOException {
        App.openWindowAndWait("addCategory.fxml", "Add category", this.user);
        initialize();
    }

    @FXML
    public void updateButton(ActionEvent actionEvent) throws IOException {
        Category category = this.categoryTableView.getSelectionModel().getSelectedItem();

        if (category == null) {
            App.showAlert("Error", "Выберите категорию", Alert.AlertType.ERROR);
            return;
        }

        App.openWindowAndWait("updateCategory.fxml", "Update category", category);
        initialize();
    }

    @FXML
    public void deleteButton(ActionEvent actionEvent) throws IOException {
        Category category = this.categoryTableView.getSelectionModel().getSelectedItem();

        if (category == null) {
            App.showAlert("Error", "Выберите категорию", Alert.AlertType.ERROR);
            return;
        }

        categoryRepository.delete(category.getId());

        App.showAlert("Info", "Категория удалена", Alert.AlertType.INFORMATION);
        initialize();
    }

    public void exitButton(ActionEvent actionEvent) throws IOException {
        this.preferences.remove(Constants.PREFERENCE_TOKEN);
        this.preferences.remove(Constants.PREFERENCE_LOGIN);

        App.openWindow("authorization.fxml", "Authorization", null);
        App.closeWindow(actionEvent);
    }
}
