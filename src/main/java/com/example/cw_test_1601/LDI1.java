package com.example.cw_test_1601;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.io.IOException;

public class LDI1 extends Controller{
    @FXML
    public TextField dealerName;

    @FXML
    private Text notFound;
    public void onClickGet(ActionEvent actionEvent) {
        String dealer = dealerName.getText().trim();
        boolean found = false;

        for (String name : selectedDealers) {
            if (name.toLowerCase().contains(dealer.toLowerCase())) {
                found = true;
                break;
            }
        }
        try {
            if (found) {
                LDI2.getDealerItems(dealer);
                notFound.setText("");
                FXMLLoader fxmlLoader = new FXMLLoader(Application.class.getResource("LDI 2.fxml"));
                Scene mainScene = new Scene(fxmlLoader.load(), 321, 216);
                Stage stage=new Stage();
                stage.setTitle(dealer);
                stage.setResizable(false);
                stage.setScene(mainScene);
                stage.show();
            } else {
                notFound.setText("Name not found. Please enter a correct name.");
            }
        } catch (
                IOException e) {
                notFound.setText("Name not found. Please enter a correct name.");

        }
    }
}



