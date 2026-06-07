package org.example.gamezone.ui;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.example.gamezone.entities.VideoGame;
import org.example.gamezone.services.VideoGameService;

import java.util.List;

public class ListGamesView {

    private Stage stage;
    private VideoGameService service;

    public ListGamesView(Stage stage, VideoGameService service) {
        this.stage = stage;
        this.service = service;
    }

    public void show() {
        Stage window = new Stage();
        window.setTitle("📋 Lista de Videojuegos");

        TableView<VideoGame> table = new TableView<>();
        table.setStyle("-fx-background-color: #12002a; -fx-border-color: #a855f7;");

        TableColumn<VideoGame, String> colTitle = new TableColumn<>("Título");
        colTitle.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getTitle()));

        TableColumn<VideoGame, String> colPrice = new TableColumn<>("Precio");
        colPrice.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty("$" + data.getValue().getPrice()));

        TableColumn<VideoGame, String> colPlatform = new TableColumn<>("Plataforma");
        colPlatform.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getPlatform()));

        TableColumn<VideoGame, String> colStock = new TableColumn<>("Stock");
        colStock.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(String.valueOf(data.getValue().getStock())));

        TableColumn<VideoGame, String> colGenre = new TableColumn<>("Género");
        colGenre.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getGenre()));

        table.getColumns().addAll(colTitle, colPrice, colPlatform, colStock, colGenre);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        List<VideoGame> games = service.getAllVideoGames();
        table.setItems(FXCollections.observableArrayList(games));

        Label title = new Label("📋 VIDEOJUEGOS EN CATÁLOGO");
        title.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #a855f7; -fx-font-family: 'Courier New';");

        VBox layout = new VBox(12, title, table);
        layout.setPadding(new Insets(20));
        layout.setStyle("-fx-background-color: linear-gradient(to bottom, #0a0a0f, #1a0533, #0a0a0f);");

        window.setScene(new Scene(layout, 750, 450));
        window.show();
    }
}