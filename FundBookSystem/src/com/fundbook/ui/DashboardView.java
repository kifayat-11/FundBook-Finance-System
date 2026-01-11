package com.fundbook.ui;

import com.fundbook.model.*;
import com.fundbook.service.DataStore;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class DashboardView {
    public static void show(Stage stage, User user) {
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(10));

        // Header
        Label lblBalance = new Label("Balance: $0.00");
        lblBalance.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        Button btnLogout = new Button("Logout");
        btnLogout.setOnAction(e -> LoginView.show(stage));
        HBox header = new HBox(20, new Label("User: " + user.getUsername()), lblBalance, btnLogout);
        root.setTop(header);

        // Table
        TableView<Transaction> table = new TableView<>();
        TableColumn<Transaction, String> colDesc = new TableColumn<>("Description");
        colDesc.setCellValueFactory(new PropertyValueFactory<>("description"));
        TableColumn<Transaction, Double> colAmt = new TableColumn<>("Amount");
        colAmt.setCellValueFactory(new PropertyValueFactory<>("amount"));
        TableColumn<Transaction, String> colType = new TableColumn<>("Type");
        colType.setCellValueFactory(new PropertyValueFactory<>("categoryType"));

        table.getColumns().addAll(colDesc, colAmt, colType);
        root.setCenter(table);

        // Inputs
        TextField tfDesc = new TextField(); tfDesc.setPromptText("Description");
        TextField tfAmt = new TextField(); tfAmt.setPromptText("Amount");
        ComboBox<String> cbType = new ComboBox<>();
        cbType.getItems().addAll("Income", "Personal Expense", "Business Expense");
        cbType.setValue("Personal Expense");
        Button btnAdd = new Button("Add");

        Runnable refresh = () -> {
            table.setItems(FXCollections.observableArrayList(DataStore.getTransactions(user.getLedgerId())));
            lblBalance.setText(String.format("Balance: $%.2f", DataStore.getBalance(user.getLedgerId())));
        };
        refresh.run();

        btnAdd.setOnAction(e -> {
            try {
                double amt = Double.parseDouble(tfAmt.getText());
                String type = cbType.getValue();
                Transaction t = type.equals("Income") ? new Income(amt, tfDesc.getText()) 
                              : new Expense(amt, tfDesc.getText(), type.replace(" Expense", ""));
                DataStore.addTransaction(user.getLedgerId(), t);
                refresh.run();
                tfDesc.clear(); tfAmt.clear();
            } catch (Exception ex) { new Alert(Alert.AlertType.ERROR, "Invalid Amount").show(); }
        });

        // Share Access
        TextField tfShareUser = new TextField(); tfShareUser.setPromptText("New User");
        PasswordField tfSharePass = new PasswordField(); tfSharePass.setPromptText("New Pass");
        Button btnShare = new Button("Share Access");
        btnShare.setOnAction(e -> {
            if(DataStore.grantAccess(user.getLedgerId(), tfShareUser.getText(), tfSharePass.getText()))
                new Alert(Alert.AlertType.INFORMATION, "Access Granted!").show();
            else new Alert(Alert.AlertType.ERROR, "User exists").show();
        });

        VBox bottom = new VBox(10, new HBox(10, tfDesc, tfAmt, cbType, btnAdd), new Separator(), new HBox(10, new Label("Add Partner:"), tfShareUser, tfSharePass, btnShare));
        bottom.setPadding(new Insets(10, 0, 0, 0));
        root.setBottom(bottom);

        stage.setScene(new Scene(root, 800, 600));
    }
}