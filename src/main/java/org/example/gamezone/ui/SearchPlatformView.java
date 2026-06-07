package org.example.gamezone.ui;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.example.gamezone.entities.VideoGame;
import org.example.gamezone.services.VideoGameService;

import java.util.List;

public class SearchPlatformView {

    private Stage stage;
    private VideoGameService service;

    public SearchPlatformView(Stage stage, VideoGameService service) {
        this.stage = stage;
        this.service = service;
    }

    public void show() {
        Stage window = new Stage();
        window.setTitle("🎮 Buscar por Plataforma");

        Label lblHeader = new Label("🎮 BUSCAR POR PLATAFORMA");
        lblHeader.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #10b981; -fx-font-family: 'Courier New';");

        Label lbl = new Label("Ingrese la plataforma:");
        lbl.setStyle("-fx-text-fill: #e2d9f3; -fx-font-family: 'Courier New';");

        TextField txtPlatform = new TextField();
        txtPlatform.setPromptText("Ej: PC, PlayStation, Xbox...");
        txtPlatform.setStyle("-fx-background-color: #12002a; -fx-text-fill: #e2d9f3; -fx-prompt-text-fill: #6d28d9;" +
                "-fx-border-color: #10b981; -fx-border-radius: 4px; -fx-background-radius: 4px;" +
                "-fx-font-family: 'Courier New';");

        Button btnSearch = new Button("🔍  Buscar");
        String normal = "-fx-pref-width: 200px; -fx-pref-height: 38px; -fx-font-size: 13px;" +
                "-fx-font-family: 'Courier New'; -fx-background-color: #12002a;" +
                "-fx-text-fill: #10b981; -fx-border-color: #10b981;" +
                "-fx-border-width: 1.5px; -fx-border-radius: 6px; -fx-background-radius: 6px; -fx-cursor: hand;";
        String hover  = "-fx-pref-width: 200px; -fx-pref-height: 38px; -fx-font-size: 13px;" +
                "-fx-font-family: 'Courier New'; -fx-background-color: #047857;" +
                "-fx-text-fill: #ffffff; -fx-border-color: #10b981;" +
                "-fx-border-width: 1.5px; -fx-border-radius: 6px; -fx-background-radius: 6px; -fx-cursor: hand;";
        btnSearch.setStyle(normal);
        btnSearch.setOnMouseEntered(e -> btnSearch.setStyle(hover));
        btnSearch.setOnMouseExited(e -> btnSearch.setStyle(normal));

        TableView<VideoGame> table = new TableView<>();
        table.setStyle("-fx-background-color: #12002a; -fx-border-color: #10b981;");

        TableColumn<VideoGame, String> colTitle = new TableColumn<>("Título");
        colTitle.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getTitle()));

        TableColumn<VideoGame, String> colPrice = new TableColumn<>("Precio");
        colPrice.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty("$" + data.getValue().getPrice()));

        TableColumn<VideoGame, String> colStock = new TableColumn<>("Stock");
        colStock.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(String.valueOf(data.getValue().getStock())));

        TableColumn<VideoGame, String> colGenre = new TableColumn<>("Género");
        colGenre.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getGenre()));

        table.getColumns().addAll(colTitle, colPrice, colStock, colGenre);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        btnSearch.setOnAction(e -> {
            List<VideoGame> games = service.findByPlatform(txtPlatform.getText().trim());
            table.setItems(FXCollections.observableArrayList(games));
        });

        VBox layout = new VBox(12, lblHeader, lbl, txtPlatform, btnSearch, table);
        layout.setPadding(new Insets(25));
        layout.setAlignment(Pos.TOP_LEFT);
        layout.setStyle("-fx-background-color: linear-gradient(to bottom, #0a0a0f, #1a0533, #0a0a0f);");

        window.setScene(new Scene(layout, 650, 450));
        window.show();
    }
}