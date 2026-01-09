package com.example.cw_test_1601;

import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.StackPane;
import javafx.scene.control.ScrollPane;
import javafx.stage.Stage;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class ImageThumbnail extends VID {
    public List<List<Object>> itemList=sortedList();
    public void start(Stage primaryStage) {

        // Create an array of image paths
        ArrayList<String> imagePaths=new ArrayList<>();
        for(List<Object> list : itemList){
            imagePaths.add(list.get(7).toString());
        }

        //  A pane to store thumbnail images
        FlowPane thumbnailPane = new FlowPane(Orientation.HORIZONTAL, 10, 10);
        thumbnailPane.setPadding(new Insets(10));
        thumbnailPane.setAlignment(Pos.CENTER);
        thumbnailPane.setStyle("-fx-background-color: #a1ffeb");


        // add images to thumbnail pane
        for (int i=0;i< imagePaths.size();i++) {
            try {
                InputStream stream = new FileInputStream(imagePaths.get(i));
                Image image = new Image(stream);
                ImageView imageView = new ImageView(image);
                imageView.setFitWidth(100);
                imageView.setFitHeight(120);

                String uniqueId = itemList.get(i).get(0).toString();

                // Event Handler for enlarging image
                imageView.setOnMouseClicked(event -> {
                    imageView.setDisable(true);
                    ImageView clickedImageView = (ImageView) event.getSource();
                    Image clickedImage = clickedImageView.getImage();
                    enlargeImage(clickedImage,uniqueId,imageView);
                });
                thumbnailPane.getChildren().add(imageView);
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
        }

        // A Pane to display all images
        ScrollPane scrollPane = new ScrollPane();
        scrollPane.setContent(thumbnailPane);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setStyle("-fx-background-color: #a1ffeb");
        // The scene to hold the pane
        Scene scene = new Scene(scrollPane, 425, 400);
        scene.getStylesheets().add(getClass().getResource("Application.css").toExternalForm());
        primaryStage.setScene(scene);
        primaryStage.setTitle("Thumbnail Images");
        primaryStage.setResizable(false);
        primaryStage.setX(790);
        primaryStage.show();
        primaryStage.setAlwaysOnTop(true);


    }
    // The method to be called when an image is clicked to enlarge
    private void enlargeImage(Image image, String ID, ImageView enlargeImage) {
        Stage enlargeStage = new Stage();
        ImageView enlargeImageView = new ImageView(image);
        enlargeImageView.setPreserveRatio(true);
        enlargeImageView.setFitWidth(400);
        enlargeImageView.setFitHeight(400);
        StackPane enlargePane = new StackPane(enlargeImageView);
        enlargePane.setStyle("-fx-background-color: #45a8a0");
        Scene enlargeScene = new Scene(enlargePane, 400, 400);
        enlargeStage.setScene(enlargeScene);
        enlargeStage.setTitle("Image Code: "+"'"+ID+"'");
        enlargeStage.show();
        enlargeStage.setAlwaysOnTop(true);

        enlargeStage.setOnCloseRequest(event -> enlargeImage.setDisable(false));
    }
}
