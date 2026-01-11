package com.fundbook.ui;

import com.fundbook.main.MainApp;
import com.fundbook.model.User;
import com.fundbook.service.DataStore;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LoginView {
    public static void show(Stage stage) {
        VBox root = new VBox(15);
        root.setAlignment(Pos.CENTER);
        
        Label title = new Label("FundBook Login");
        title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        TextField userField = new TextField(); userField.setPromptText("Username");
        PasswordField passField = new PasswordField(); passField.setPromptText("Password");
        
        Button btnLogin = new Button("Login");
        Button btnRegister = new Button("Register New Account");

        btnLogin.setOnAction(e -> {
            User u = DataStore.login(userField.getText(), passField.getText());
            if (u != null) DashboardView.show(stage, u);
            else new Alert(Alert.AlertType.ERROR, "Invalid Credentials").show();
        });

        btnRegister.setOnAction(e -> {
            if (DataStore.registerUser(userField.getText(), passField.getText()))
                new Alert(Alert.AlertType.INFORMATION, "Registered! Please Login.").show();
            else
                new Alert(Alert.AlertType.ERROR, "Username Taken").show();
        });

        root.getChildren().addAll(title, userField, passField, btnLogin, btnRegister);
        stage.setScene(new Scene(root, 300, 400));
        stage.show();
    }
}