package com.example.cw_test_1601;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class AvailableItems extends Storage implements Initializable {
    public List<List<Object>> mainList = getItemDetailsList();
    @FXML
    public TableView<Available> availableTable;
    @FXML
    public TableColumn<Available, String> availableCode;
    @FXML
    public TableColumn<Available, String> availableName;

    ObservableList<Available> list = FXCollections.observableArrayList();

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        availableCode.setCellValueFactory(new PropertyValueFactory<>("Code"));
        availableName.setCellValueFactory(new PropertyValueFactory<>("Name"));
        for (List<Object> lists : mainList) {
            list.add(new Available(lists.get(0).toString(), lists.get(1).toString()));
        }
        availableTable.setItems(list);
    }

}
