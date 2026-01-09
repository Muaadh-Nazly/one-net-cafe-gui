package com.example.cw_test_1601;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;


public class Controller extends Storage {

    public static List<String> selectedDealers=new ArrayList<>(List.of());
    @FXML
    public Button sddBtn;
    @FXML
    public Button vrlBtn;

    // Method for adding item details
    public void onClickAIDButton(ActionEvent actionEvent) throws IOException {
        Stage prevStage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        prevStage.close();
        prevStage.centerOnScreen();
        Stage aidStage = new Stage();
        FXMLLoader fxmlLoader = new FXMLLoader(Application.class.getResource("AID.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 500, 800);
        aidStage.setTitle("Add Item");
        aidStage.setScene(scene);
        aidStage.setResizable(false);
        aidStage.show();

        aidStage.setOnCloseRequest(event -> {
            event.consume();
            aidStage.close();
            prevStage.show();
            prevStage.centerOnScreen();

            prevStage.setOnCloseRequest(prevEvent -> System.exit(1));
        });
    }

    // Method to delete an item from list
    public void onClickDIDButton(ActionEvent actionEvent) throws IOException {
        Stage prevStage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        prevStage.close();
        Stage didStage = new Stage();
        FXMLLoader fxmlLoader = new FXMLLoader(Application.class.getResource("DID.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 496,495);
        didStage.setTitle("Delete Item");
        didStage.setScene(scene);
        didStage.setResizable(false);
        didStage.show();
        DID did=new DID();
        Stage availableStage=new Stage();

        didStage.setOnCloseRequest(event -> {
                event.consume();
                didStage.close();
                prevStage.show();
                prevStage.centerOnScreen();
                availableStage.close();
                prevStage.setOnCloseRequest(prevEvent -> System.exit(1));
        });

    }

    // Method to update an item from the list
    public void onClickUIDButton(ActionEvent actionEvent) throws IOException {
        Stage prevStage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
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
            prevStage.show();
            prevStage.centerOnScreen();
            prevStage.setOnCloseRequest(prevEvent -> System.exit(1));
        });
    }
    // Method to View items in a table view
    public void onClickVIDButton(ActionEvent actionEvent) throws IOException {
        Stage prevStage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        prevStage.close();
        Stage vidStage = new Stage();
        FXMLLoader fxmlLoader = new FXMLLoader(Application.class.getResource("VID.fxml"));
        Scene vidScene = new Scene(fxmlLoader.load(), 762, 511);
        vidStage.setTitle("Viewing Item Details");
        vidStage.setScene(vidScene);
        vidStage.setResizable(false);
        vidStage.setX(30);
        vidStage.show();
        // New scene for thumbnail images
        ImageThumbnail imgThumbnail = new ImageThumbnail();
        Stage imageStage = new Stage();
        imgThumbnail.start(imageStage);
        new VID();

        vidStage.setOnCloseRequest(event -> {
            event.consume();
            vidStage.close();
            imageStage.close();
            prevStage.show();
            prevStage.centerOnScreen();

            prevStage.setOnCloseRequest(prevEvent -> System.exit(1));
        });
    }

    // Method to save the items details into a serialized '.ser' byte coded file
    public void onClickSIDButton(ActionEvent actionEvent) throws IOException {
        SID sid = new SID();
        sid.mainList = getItemDetailsList();
        File file = new File("Saved Details.ser");
        file.setWritable(true);
        FileOutputStream fileOutput = new FileOutputStream(file);
        ObjectOutputStream objectOutput = new ObjectOutputStream(fileOutput);
        objectOutput.writeObject(sid);
        file.setWritable(false);

        Group platform=new Group();
        platform.getChildren().removeAll();
        String content=getItemDetailsList().size()+" items are saved into text file:\n\nFile Name: "+file.getName();
        Scene textScene = new Scene(platform,600,200);
        textScene.setFill(Color.web("#005c7c"));
        Text text=new Text(35,50,content);
        text.setFill(Color.WHITE);
        Font font = new Font(32);
        text.setFont(font);
        platform.getChildren().add(text);
        Stage sddStage= new Stage();
        sddStage.setScene(textScene);
        sddStage.show();
        sddStage.setResizable(false);
    }

    // Method to get the randomly selected dealers
    public List<String> onClickSDDButton() throws IOException {
        sddBtn.setDisable(true); // The dealers should be able to select only once
        selectedDealers= SDD.select();
        Group platform=new Group();
        platform.getChildren().removeAll();
        String content="Selected dealers are:\n\n"+selectedDealers.toString();
        Scene textScene = new Scene(platform,600,150);
        textScene.setFill(Color.web("#00a6e1"));
        Text text=new Text(35,50,content);
        Font font = new Font(32);
        text.setFont(font);
        platform.getChildren().add(text);
        Stage sddStage= new Stage();
        sddStage.setScene(textScene);
        sddStage.show();

        sddStage.setOnCloseRequest(event -> sddBtn.setDisable(false));
        return selectedDealers;
    }

    // Method to display all the dealer details in a table
    public void onClickVRLButton(ActionEvent e) throws IOException {
        vrlBtn.setDisable(true);
        FXMLLoader fxmlLoader = new FXMLLoader(Application.class.getResource("VRL.fxml"));
        Scene mainScene = new Scene(fxmlLoader.load(), 300, 200);
        Stage vrlStage=new Stage();
        vrlStage.setTitle("View Dealer Details");
        vrlStage.setResizable(false);
        vrlStage.setScene(mainScene);
        vrlStage.show();

        vrlStage.setOnCloseRequest(event -> {
            event.consume();
            vrlStage.close();
            vrlBtn.setDisable(false);
        });
    }

    // Method to display the dealer item details when a selected dealer is entered
    public void onClickLDIButton(ActionEvent actionEvent) throws IOException {
        Stage prevStage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        prevStage.close();
        Stage ldiStage = new Stage();
        FXMLLoader fxmlLoader = new FXMLLoader(Application.class.getResource("LDI 1.fxml"));
        Scene ldiScene = new Scene(fxmlLoader.load(), 620, 321);
        ldiStage.setTitle("Viewing Dealer Items");
        ldiStage.setScene(ldiScene);
        ldiStage.setResizable(false);
        ldiStage.show();

        ldiStage.setOnCloseRequest(event -> {
            event.consume();
            ldiStage.close();
            prevStage.show();
            prevStage.centerOnScreen();

            prevStage.setOnCloseRequest(prevEvent -> System.exit(1));
        });
    }
}


