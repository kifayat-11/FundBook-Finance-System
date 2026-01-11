package com.fundbook.main;

import com.fundbook.ui.LoginView;
import javafx.application.Application;
import javafx.stage.Stage;

public class MainApp extends Application {
    
    @Override
    public void start(Stage stage) {
        stage.setTitle("FundBook System");
        // This hands control over to your Login Screen
        LoginView.show(stage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}