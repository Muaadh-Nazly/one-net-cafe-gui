package com.example.cw_test_1601;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyEvent;
import javafx.scene.text.Text;
import javafx.stage.FileChooser;
import javafx.stage.Stage;


public class AID extends Application {

    public Button saveBtn;
    public Button fileChooser;
    public DatePicker addedDate;
    @FXML
    public Text errorCallDate;
    @FXML
    public Text errorCallNum;
    @FXML
    public Text errorCallStr;

    public TextField itemBrand;

    public TextField itemCategory;

    public TextField itemCode;

    public ImageView itemImage;

    public TextField itemName;

    public TextField itemPrice;

    public TextField itemQuantity;
    public Text codeText;
    public Text nameText;
    public Text brandText;

    public Text categoryText;
    public Text dateText;
    public Text priceQuantityText;
    public Text quantityText;
    public Text priceText;

    double price;
    int quantity;
    int code;

    String imageLocation;

    List<Object> list;


    // Main method to check every other methods for user validation
    public void onSaveBtnClick(ActionEvent AID) {
        validationNumeric();
        validationEmpty();
        validationDate();
        validationCharacterCount();
        validationCode();
        validationImage();

        try {
            // If all validations are successful item details will be added
            if (validationCode() && validationDate() && validationEmpty() && validationNumeric() && validationCharacterCount()
                    && validationImage()) {
                list = new ArrayList<>(
                        Arrays.asList(itemCode.getText(), itemName.getText(), itemBrand.getText(), itemPrice.getText(),
                                itemQuantity.getText(), itemCategory.getText(), addedDate.getValue().toString(),
                                imageLocation,Double.parseDouble(String.valueOf(Double.parseDouble(itemPrice.getText())*Integer.parseInt(itemQuantity.getText())))));

                // To add another item details
                confirmation(AID);
                mainList.add(list);
            }
        } catch (Exception ignored) {
        }
    }
    boolean validationCode() {
        try {
            code = Integer.parseInt(itemCode.getText());
        }
        catch (RuntimeException ignored) {
            errorCallStr.setText("Enter integer value for Code");
            codeText.setText("Enter integer value for Code");
            return false;
        }
        for (List<Object> item : mainList) {
            String duplicate = item.get(0).toString();
            if (itemCode.getText().equals(duplicate)) {
                errorCallNum.setText("Code already Exist");
                codeText.setText("Code already Exist");
                return false;
            }else {
                if(itemCode.getText().length()>18){
                    errorCallNum.setText("Integer count cannot be greater than 18");
                    return false;
                }else{
                    errorCallNum.setText("");
                }
            }
        }
    return true;
    }

    boolean validationDate() {
        try {
            if (addedDate.getValue().isAfter(LocalDate.now()))
                errorCallDate.setText("Enter a valid date");
            else {
                errorCallDate.setText("");
                return true;
            }
        } catch (Exception e) {
            errorCallDate.setText("Enter Date Value");
            return false;
        }
        return false;
    }

    // Check numeric values for price and quantity
    boolean validationNumeric() {
        try {
            price = Double.parseDouble(itemPrice.getText());
            quantity = Integer.parseInt(itemQuantity.getText());
            errorCallNum.setText("");
            return true;
        } catch (Exception e) {
            errorCallNum.setText("Enter Integer value for Price and Quantity");
            return false;
        }
    }

    // Check for empty fields or inputs
    boolean validationEmpty() {
        if (itemCode.getText().isEmpty() || itemName.getText().isEmpty() ||
                itemBrand.getText().isEmpty() || itemCategory.getText().isEmpty() ||
                itemPrice.getText().isEmpty() || itemQuantity.getText().isEmpty()) {
            errorCallStr.setText("Field cannot be empty");
            return false;
        } else {
            errorCallStr.setText("");
            return true;
        }
    }

    // Check for two words or more
    boolean validationCharacterCount() {
        if (itemName.getText().length()>18 || itemBrand.getText().length()>18
                || itemCategory.getText().length()>18) {

            errorCallStr.setText("Maximum field length is 18");
            return false;
        } else {
            return true;
        }
    }
    boolean validationImage() {
        if (itemImage.getImage() == null) {
            errorCallStr.setText("Choose an Image");
            return false;
        }
        errorCallStr.setText("");
        return true;
    }

    // File chooser for image. Filters are added
    public String onChooseBtnClick() throws FileNotFoundException {
        try {
            FileChooser.ExtensionFilter imageFilter = new FileChooser.ExtensionFilter("Image Files", "*.jpg", "*.png",
                    "*.jpeg");
            FileChooser chooser = new FileChooser();
            chooser.getExtensionFilters().add(imageFilter);
            File fileLocation = chooser.showOpenDialog(null);
            imageLocation = fileLocation.getAbsolutePath();
            InputStream stream = new FileInputStream(imageLocation);
            Image image = new Image(stream);
            itemImage.setImage(image);
            itemImage.setFitWidth(140);
            itemImage.setFitHeight(160);
        } catch (RuntimeException ignored) {
        }
        return imageLocation;

    }

    public void confirmation(ActionEvent event) {

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Save the current data");
        confirm.setContentText("Do you want to add another item to the list? ");

        if (confirm.showAndWait().get() == ButtonType.OK) {
            itemCode.clear();
            itemName.clear();
            itemBrand.clear();
            itemPrice.clear();
            itemQuantity.clear();
            itemCategory.clear();
            addedDate.setValue(null);
            itemImage.setImage(null);

        } else {
            event.consume();
            Stage prevStage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            prevStage.close();
            FXMLLoader homeFXML = new FXMLLoader(Application.class.getResource("Home.fxml"));
            Scene scene1 = null;
            try {
                scene1 = new Scene(homeFXML.load(), 702, 573);
            } catch (IOException ignored) {
            }
            Stage homePage = new Stage();
            homePage.show();
            homePage.setScene(scene1);
            homePage.centerOnScreen();
        }
    }

    // Return the list so that other classes can use
    public static List<List<Object>> getAidList() {
        return mainList;
    }


    public void onCodeRelease(KeyEvent keyEvent) {
        codeText.setText("");
        try {
            if (!validationCode()) {
                errorCallStr.setText("");
                errorCallNum.setText("");

                itemCode.setText(itemCode.getText().substring(0, 9));
                itemCode.positionCaret(9);

            } else if (itemCode.getText().length() == 0) {
                codeText.setText("Cannot be empty");
            }else{
                codeText.setText("");
            }
        }catch (StringIndexOutOfBoundsException ignored) {}
    }
    public void onNameReleased(KeyEvent keyEvent) {
        if(!validationCharacterCount()){
            itemName.setText(itemName.getText().substring(0,18));
            itemName.positionCaret(18);
            errorCallStr.setText("");

        }else if(itemName.getText().length()==0){
            nameText.setText("Cannot be empty");
        }else{
            nameText.setText("");
        }
    }

    public void onBrandReleased(KeyEvent keyEvent) {
        if(!validationCharacterCount()){
            itemBrand.setText(itemBrand.getText().substring(0,18));
            itemBrand.positionCaret(18);
            errorCallStr.setText("");

        }else if(itemBrand.getText().length()==0){
            brandText.setText("Cannot be empty");
        }else{
            brandText.setText("");
        }
    }

    public void onPriceReleased(KeyEvent keyEvent) {
        errorCallNum.setText("");
        try{
            double price=Double.parseDouble(itemPrice.getText());
            priceText.setText("");
            if(itemPrice.getText().length()>18) {
                itemPrice.setText(itemPrice.getText().substring(0, 18));
                itemPrice.positionCaret(18);
            }else{
                priceText.setText("");
            }
        }
        catch (NumberFormatException ignored) {
            priceText.setText("Enter numeric Value");
        }catch (StringIndexOutOfBoundsException ignored) {}
    }

    public void onQuantityReleased(KeyEvent keyEvent) {
        errorCallNum.setText("");
        quantityText.setText("");
        try {
            int quantity = Integer.parseInt(itemQuantity.getText());
        } catch (NumberFormatException ignored) {
            quantityText.setText("Enter numeric Value");
        }
        try {
            itemQuantity.setText(itemQuantity.getText().substring(0, 9));
            itemQuantity.positionCaret(9);
        } catch (StringIndexOutOfBoundsException ignored) {
        }
    }

    public void onCategoryReleased(KeyEvent keyEvent) {
        try {
            if (!validationCharacterCount()) {
                itemCategory.setText(itemCategory.getText().substring(0, 18));
                itemCategory.positionCaret(18);
                errorCallStr.setText("");
            } else if (itemCategory.getText().length() == 0) {
                categoryText.setText("Cannot be empty");
            } else {
                categoryText.setText("");
            }
        }catch (StringIndexOutOfBoundsException ignored) {}
    }
    public void onDateReleased(Event event) {
        if(!validationDate()){
            errorCallDate.setText("");
            dateText.setText("Enter a valid date value");
        }else{
            dateText.setText("");
        }
    }

}
