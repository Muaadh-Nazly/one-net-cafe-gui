package com.example.cw_test_1601;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.text.Text;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class LDI2 extends Controller implements Initializable {
    @FXML
    public TextField dealerName;

    @FXML
    private Text notFound;
    static List<List<Object>> details = new ArrayList<>(List.of());
    static ObservableList<DealerItems> dealerItems = FXCollections.observableArrayList();
    @FXML
    public TableView<DealerItems> dealerItemsTable = new TableView<>();

    @FXML
    public TableColumn<DealerItems, String> itemName;

    @FXML
    public TableColumn<DealerItems, String> itemBrand;

    @FXML
    public TableColumn<DealerItems, Double> itemPrice;
    @FXML
    public TableColumn<DealerItems, Integer> itemQuantity;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        itemName.setCellValueFactory(new PropertyValueFactory<>("itemName"));
        itemBrand.setCellValueFactory(new PropertyValueFactory<>("itemBrand"));
        itemPrice.setCellValueFactory(new PropertyValueFactory<>("itemPrice"));
        itemQuantity.setCellValueFactory(new PropertyValueFactory<>("itemQuantity"));

        itemName.setReorderable(false);
        itemName.setResizable(false);
        itemBrand.setReorderable(false);
        itemBrand.setResizable(false);
        itemQuantity.setReorderable(false);
        itemQuantity.setResizable(false);
        itemPrice.setReorderable(false);
        itemPrice.setResizable(false);

        dealerItemsTable.setItems(dealerItems);
    }
    public static void getDealerItems(String dealer) throws IOException {
        File file = new File(dealer+".txt");
        file.setReadOnly();
        BufferedReader reader = new BufferedReader(new FileReader(dealer + ".txt"));
        reader.readLine(); // skip first line as it is dealer details.(Not item details)
        String line;
        dealerItems.clear(); // To view a fresh table
        details.clear();
        while ((line = reader.readLine()) != null) {
            details.add(List.of(line.split(",")));
        }
        for (List<Object> objects : details) {
            dealerItems.add(new DealerItems(objects.get(0).toString().trim(), objects.get(1).toString().trim(), Double.parseDouble(objects.get(2).toString().trim()), Integer.parseInt(objects.get(3).toString().trim())));
        }
    }

}





