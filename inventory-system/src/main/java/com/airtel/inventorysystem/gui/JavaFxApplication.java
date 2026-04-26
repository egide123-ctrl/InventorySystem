package com.airtel.inventorysystem.gui;

import com.airtel.inventorysystem.InventorySystemApplication;
import com.airtel.inventorysystem.model.Asset;
import com.airtel.inventorysystem.service.AssetService;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;

import java.time.LocalDate;

public class JavaFxApplication extends Application {

    private ConfigurableApplicationContext context;
    private Label totalCountLabel = new Label("Total Assets: 0");

    @Override
    public void init() {
        this.context = new SpringApplicationBuilder()
                .sources(InventorySystemApplication.class)
                .run();
    }

    @Override
    public void start(Stage primaryStage) {
        showLoginDialog(primaryStage);
    }

    private void showLoginDialog(Stage primaryStage) {
        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setTitle("IMS - SysAdmin Login");
        dialog.setHeaderText("Airtel Inventory System Login");

        ButtonType loginButtonType = new ButtonType("Login", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(loginButtonType, ButtonType.CANCEL);

        GridPane grid = new GridPane();
        grid.setHgap(10); grid.setVgap(10);
        grid.setPadding(new Insets(20, 150, 10, 10));

        TextField username = new TextField();
        username.setPromptText("RegNo1 (24rp01840)");
        PasswordField password = new PasswordField();
        password.setPromptText("RegNo2 (24rp00524)");

        grid.add(new Label("Username:"), 0, 0);
        grid.add(username, 1, 0);
        grid.add(new Label("Password:"), 0, 1);
        grid.add(password, 1, 1);

        dialog.getDialogPane().setContent(grid);

        dialog.showAndWait().ifPresent(response -> {
            if (response == loginButtonType) {
                // VALIDATION BASED ON YOUR SUBMISSION RULES
                if (username.getText().equals("24rp01840") && password.getText().equals("24rp00524")) {
                    showMainDashboard(primaryStage);
                } else {
                    Alert alert = new Alert(Alert.AlertType.ERROR, "Invalid Credentials!");
                    alert.showAndWait();
                    showLoginDialog(primaryStage); // Loop back to login
                }
            } else {
                Platform.exit();
            }
        });
    }

    private void showMainDashboard(Stage primaryStage) {
        AssetService assetService = context.getBean(AssetService.class);
        TabPane tabPane = new TabPane();

        // --- TAB 1: REGISTER ---
        Tab regTab = new Tab("1. Register Asset");
        regTab.setClosable(false);
        GridPane form = new GridPane();
        form.setHgap(10); form.setVgap(15);
        form.setPadding(new Insets(30));
        form.setAlignment(Pos.CENTER);

        TextField nameField = new TextField();
        TextField serialField = new TextField();
        TextField staffField = new TextField();
        DatePicker datePicker = new DatePicker(LocalDate.now());
        ComboBox<String> statusBox = new ComboBox<>();
        statusBox.getItems().addAll("Available", "Assigned", "Under Repair");
        statusBox.setValue("Available");

        form.add(new Label("Asset Name:"), 0, 0); form.add(nameField, 1, 0);
        form.add(new Label("Serial Number:"), 0, 1); form.add(serialField, 1, 1);
        form.add(new Label("Assigned To:"), 0, 2); form.add(staffField, 1, 2);
        form.add(new Label("Date:"), 0, 3); form.add(datePicker, 1, 3);
        form.add(new Label("Status:"), 0, 4); form.add(statusBox, 1, 4);

        Button saveBtn = new Button("Register Asset");
        saveBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-weight: bold;");
        form.add(saveBtn, 1, 5);
        regTab.setContent(form);

        // --- TAB 2: INVENTORY & AUDIT ---
        Tab searchTab = new Tab("2. Inventory & Audit");
        searchTab.setClosable(false);
        TableView<Asset> table = new TableView<>();
        setupTable(table);

        TextField searchField = new TextField();
        searchField.setPromptText("Search...");
        Button deleteBtn = new Button("Delete");
        deleteBtn.setStyle("-fx-background-color: #f44336; -fx-text-fill: white;");
        Button exportBtn = new Button("Export CSV (Audit)");
        exportBtn.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white; -fx-font-weight: bold;");

        HBox topBar = new HBox(15, new Label("Search:"), searchField, deleteBtn, exportBtn, totalCountLabel);
        topBar.setAlignment(Pos.CENTER_LEFT);
        topBar.setPadding(new Insets(10));

        VBox searchLayout = new VBox(10, topBar, table);
        searchLayout.setPadding(new Insets(15));
        searchTab.setContent(searchLayout);

        tabPane.getTabs().addAll(regTab, searchTab);

        // Logic
        saveBtn.setOnAction(e -> {
            if (!nameField.getText().isEmpty()) {
                Asset asset = new Asset();
                asset.setAssetName(nameField.getText());
                asset.setSerialNumber(serialField.getText());
                asset.setAssignedTo(staffField.getText());
                asset.setAssignmentDate(datePicker.getValue());
                asset.setStatus(statusBox.getValue());
                assetService.saveAsset(asset);
                updateUI(table, assetService);
                tabPane.getSelectionModel().select(searchTab);
            }
        });

        exportBtn.setOnAction(e -> {
            try {
                assetService.exportToCSV("Airtel_Audit_Report.csv");
                new Alert(Alert.AlertType.INFORMATION, "Exported Successfully!").showAndWait();
            } catch (Exception ex) { ex.printStackTrace(); }
        });

        deleteBtn.setOnAction(e -> {
            Asset selected = table.getSelectionModel().getSelectedItem();
            if (selected != null) {
                assetService.deleteAsset(selected.getId());
                updateUI(table, assetService);
            }
        });

        updateUI(table, assetService);
        primaryStage.setScene(new Scene(tabPane, 950, 700));
        primaryStage.setTitle("Airtel IMS - SysAdmin: 24rp01840");
        primaryStage.show();
    }

    private void setupTable(TableView<Asset> table) {
        TableColumn<Asset, String> nameCol = new TableColumn<>("Asset");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("assetName"));
        TableColumn<Asset, String> serialCol = new TableColumn<>("Serial");
        serialCol.setCellValueFactory(new PropertyValueFactory<>("serialNumber"));
        TableColumn<Asset, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));
        table.getColumns().addAll(nameCol, serialCol, statusCol);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
    }

    private void updateUI(TableView<Asset> table, AssetService service) {
        var allAssets = service.getAllAssets();
        table.getItems().setAll(allAssets);
        totalCountLabel.setText("Total Assets: " + allAssets.size());
    }

    @Override
    public void stop() {
        if (context != null) context.close();
        Platform.exit();
    }
}