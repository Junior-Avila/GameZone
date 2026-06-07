package org.example.gamezone.ui;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.example.gamezone.entities.Sale;
import org.example.gamezone.services.VideoGameService;

import java.util.List;

public class SalesView {

    private Stage stage;
    private VideoGameService service;

    public SalesView(Stage stage, VideoGameService service) {
        this.stage = stage;
        this.service = service;
    }

    public void show() {
        Stage window = new Stage();
        window.setTitle("📊 Ventas Realizadas");

        Label lblHeader = new Label("📊 HISTORIAL DE VENTAS");
        lblHeader.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #ec4899; -fx-font-family: 'Courier New';");

        TableView<Sale> table = new TableView<>();
        table.setStyle("-fx-background-color: #12002a; -fx-border-color: #ec4899;");

        TableColumn<Sale, String> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getId().substring(0, 8)));

        TableColumn<Sale, String> colGame = new TableColumn<>("Videojuego");
        colGame.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getVideoGame().getTitle()));

        TableColumn<Sale, String> colQty = new TableColumn<>("Cantidad");
        colQty.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(String.valueOf(data.getValue().getQuantity())));

        TableColumn<Sale, String> colUnit = new TableColumn<>("Precio Unit.");
        colUnit.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty("$" + data.getValue().getUnitPrice()));

        TableColumn<Sale, String> colTotal = new TableColumn<>("Total");
        colTotal.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty("$" + data.getValue().getTotal()));

        TableColumn<Sale, String> colDate = new TableColumn<>("Fecha");
        colDate.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getSaleDate().toString().substring(0, 19)));

        table.getColumns().addAll(colId, colGame, colQty, colUnit, colTotal, colDate);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        List<Sale> sales = service.getAllSales();
        table.setItems(FXCollections.observableArrayList(sales));

        VBox layout = new VBox(12, lblHeader, table);
        layout.setPadding(new Insets(25));
        layout.setAlignment(Pos.TOP_LEFT);
        layout.setStyle("-fx-background-color: linear-gradient(to bottom, #0a0a0f, #1a0533, #0a0a0f);");

        window.setScene(new Scene(layout, 850, 450));
        window.show();
    }
}