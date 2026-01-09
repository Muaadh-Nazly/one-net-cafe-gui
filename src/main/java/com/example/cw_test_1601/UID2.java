package com.example.cw_test_1601;

import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyEvent;
import javafx.scene.text.Text;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.*;
import java.time.LocalDate;
import java.util.ConcurrentModificationException;
import java.util.List;

public class UID2 extends Storage{

    public List<List<Object>> mainList =getItemDetailsList();
    public TextField itemCode;
    public TextField itemName;
    public TextField itemBrand;
    public TextField itemCategory;
    public TextField itemPrice;
    public TextField itemQuantity;
    public DatePicker addedDate;
    public ImageView itemImage;
    public Button fileChooser;
    public Text errorCallStr;
    public Text errorCallNum;
    public Text errorCallDate;

    public Text codeText;
    public Text dateText;
    public Text nameText;
    public Text brandText;
    public Text priceText;
    public Text quantityText;
    public Text categoryText;
    int code;
    double price;
    int quantity;
    public String prevImageLocation,currentImageLocation;

    public static List<Object> updList;



    // To check the previous version of the item
    public void onPreviewBtnClick() throws IOException {
        errorCallDate.setText("");
        errorCallNum.setText("");
        errorCallStr.setText("");
        updList=getUpdList();
        itemCode.setText(updList.get(0).toString());
        itemName.setText(updList.get(1).toString());
        itemBrand.setText(updList.get(2).toString());
        itemPrice.setText(updList.get(3).toString());
        itemQuantity.setText(updList.get(4).toString());
        itemCategory.setText(updList.get(5).toString());
        addedDate.setValue(LocalDate.parse(updList.get(6).toString()));
        FileInputStream stream=new FileInputStream(updList.get(7).toString());
        Image image=new Image(stream);
        itemImage.setImage(image);
        codeText.setText("");
        nameText.setText("");
        brandText.setText("");
        priceText.setText("");
        quantityText.setText("");
        categoryText.setText("");
        dateText.setText("");
    }
    // To validate the user input
    public List<List<Object>> onUpdateBtnClick(ActionEvent UID) {
        try{
            for(List<Object> item: mainList){
                if(item.get(0).equals(updList.get(0))){
                    prevImageLocation=updList.get(7).toString();// Need to store this value as it saved as image in other
                    mainList.remove(item);// Remove the item to avoid congestion of item code
                }
            }
        }catch(ConcurrentModificationException ignored){}
        validationCode();
        validationNumeric();
        validationEmpty();
        validationDate();
        validationCharacterCount();
        validationImage();

        // Setting new value
        try {
            if (validationDate() && validationEmpty() && validationNumeric() && validationCharacterCount() && validationCode() &&validationImage()) {
                updList.set(0, itemCode.getText());
                updList.set(1, itemName.getText());
                updList.set(2,itemBrand.getText());
                updList.set(3,itemPrice.getText());
                updList.set(4,itemQuantity.getText());
                updList.set(5,itemCategory.getText());
                updList.set(6,addedDate.getValue());

                if(currentImageLocation==null) {
                    updList.set(7, prevImageLocation);
                }else {
                    updList.set(7,currentImageLocation);
                }
                updList.set(8,Double.parseDouble(itemPrice.getText())*Integer.parseInt(itemQuantity.getText()));
                mainList.add(updList);
                confirmation(UID);
                return mainList;
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return mainList;
    }

    boolean validationCode() {
        try {
            code = Integer.parseInt(itemCode.getText());
        }
        catch (RuntimeException ignored) {
            errorCallStr.setText("Enter integer value for Code");
            return false;
        }
        for (List<Object> item : mainList) {
            String duplicate = item.get(0).toString();
            if (itemCode.getText().equals(duplicate)) {
                errorCallNum.setText("Code already Exist");
                return false;
            }else {
                errorCallNum.setText("");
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
    public String onChooseBtnClick() throws FileNotFoundException {
        try{
            FileChooser.ExtensionFilter imageFilter = new FileChooser.ExtensionFilter("Image Files", "*.jpg", "*.png","*.jpeg");
            FileChooser chooser = new FileChooser();
            chooser.getExtensionFilters().add(imageFilter);
            File fileLocation = chooser.showOpenDialog(null);
            currentImageLocation= fileLocation.getAbsolutePath();
            InputStream stream = new FileInputStream(currentImageLocation);
            Image image=new Image(stream);
            itemImage.setImage(image);
            itemImage.setFitWidth(140);
            itemImage.setFitHeight(160);
        }catch (RuntimeException ignored){}
        return currentImageLocation;

    }
    public void confirmation(ActionEvent e) throws IOException {

        Alert alert=new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Update the Item Details");
        alert.setContentText("This is your updated list "+updList+"\nDo you want to update another item ? ");

        // Get another code to update
        if(alert.showAndWait().get()== ButtonType.OK){
            Stage prevStage = (Stage) ((Node) e.getSource()).getScene().getWindow();
            prevStage.close();
            Stage uidStage = new Stage();
            FXMLLoader fxmlLoader = new FXMLLoader(Application.class.getResource("UID 1.fxml"));
            Scene scene = new Scene(fxmlLoader.load(), 478, 496);
            uidStage.setTitle("Updating Item's Code");
            uidStage.setScene(scene);
            uidStage.setResizable(false);
            uidStage.show();

            uidStage.setOnCloseRequest(event -> {
                event.consume();
                uidStage.close();
                FXMLLoader homeFXML = new FXMLLoader(Application.class.getResource("Home.fxml"));
                Scene scene1 = null;
                try {
                    scene1 = new Scene(homeFXML.load(), 702, 573);
                } catch (IOException ignored) {
                }
                Stage homePage = new Stage();
                homePage.show();
                homePage.setScene(scene1);
                homePage.setResizable(false);
                homePage.centerOnScreen();
            });
        }
        else {
            e.consume();
            Stage prevStage = (Stage) ((Node) e.getSource()).getScene().getWindow();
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

    public void onCodeRelease(KeyEvent keyEvent) {
        updList=getUpdList();
        codeText.setText("");
        errorCallNum.setText("");
        try {
            code = Integer.parseInt(itemCode.getText());
        }catch (NumberFormatException ignored){
            codeText.setText("Enter numeric value");
        }
        try {
            itemCode.setText(itemCode.getText().substring(0, 9));
            itemCode.positionCaret(9);

        }catch (StringIndexOutOfBoundsException ignored){}

        if (itemCode.getText().equals(updList.get(0))) {
            codeText.setText("");
        }else{
            for (List<Object> item : mainList) {
                String duplicate = item.get(0).toString();
                if(itemCode.getText().equals(duplicate)){
                    codeText.setText("code already exists");
                    break;
                }
            }
        }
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
        }catch (RuntimeException ignored) {}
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
