
package com.example.cw_test_1601;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.List;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.CheckBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Application extends javafx.application.Application {

    public static List<List<Object>> mainList = new ArrayList<>(List.of());
    public TextField userName;
    public CheckBox showPassword;
    public PasswordField passwordHidden;
    public TextField passwordVisible;
    public Text loginError;

    @Override
    public void start(Stage stage) throws IOException {
            FXMLLoader fxmlLoader = new FXMLLoader(Application.class.getResource("Login.fxml"));
            Scene mainScene = new Scene(fxmlLoader.load(), 627, 445 );
            stage.setTitle("Login");
            stage.setResizable(false);
            stage.setScene(mainScene);
            stage.show();

        stage.setOnCloseRequest(event -> System.exit(1));


    }
    public static void main(String[] args) {
        launch();
    }

    // Method to get thee previously saved items from file
    public  List<List<Object>> getPrevList() throws IOException, ClassNotFoundException {
        FileInputStream fileInput = new FileInputStream("Saved Details.ser");
        ObjectInputStream objectInput = new ObjectInputStream(fileInput);
        SID aidObject = (SID) objectInput.readObject();

        mainList.addAll(aidObject.mainList);
        return mainList;
    }

    public void onLoginBtn(ActionEvent actionEvent) throws IOException {
        if(userName.getText().equals("The Boss")&& (passwordHidden.getText().equals("TheBoss1970")||passwordVisible.getText().equals("TheBoss1970"))){
            try{
                mainList=getPrevList();
            }catch(Exception ignored){}
            Stage loginStage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            loginStage.close();
            Stage homeStage = new Stage();
            FXMLLoader fxmlLoader = new FXMLLoader(Application.class.getResource("Home.fxml"));
            Scene mainScene = new Scene(fxmlLoader.load(), 702, 573 );
            homeStage.setTitle("Cafe!");
            homeStage.setResizable(false);
            homeStage.setScene(mainScene);
            homeStage.show();

        homeStage.setOnCloseRequest(event -> System.exit(1));
        }else{
            loginError.setText("User Name or Password is Invalid");
        }
    }

    public void onMouseClick(MouseEvent mouseEvent) {
        if (showPassword.isSelected()) {
            passwordVisible.setText(passwordHidden.getText());
            passwordVisible.setVisible(true);
            passwordHidden.setVisible(false);
            return;
        }
        passwordVisible.setText(passwordHidden.getText());
        passwordVisible.setVisible(false);
        passwordHidden.setVisible(true);
    }
}