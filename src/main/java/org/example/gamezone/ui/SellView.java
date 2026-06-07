package org.example.gamezone.ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.example.gamezone.entities.Sale;
import org.example.gamezone.services.VideoGameService;

public class SellView {

    private Stage stage;
    private VideoGameService service;

    public SellView(Stage stage, VideoGameService service) {
        this.stage = stage;
        this.service = service;
    }

    public void show() {
        Stage window = new Stage();
        window.setTitle("💰 Realizar Venta");

        Label lblHeader = new Label("💰 REALIZAR VENTA");
        lblHeader.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #f59e0b; -fx-font-family: 'Courier New';");

        Label lblTitle = new Label("Título del videojuego:");
        lblTitle.setStyle("-fx-text-fill: #e2d9f3; -fx-font-family: 'Courier New';");

        TextField txtTitle = new TextField();
        txtTitle.setPromptText("Título del videojuego...");
        txtTitle.setStyle("-fx-background-color: #12002a; -fx-text-fill: #e2d9f3; -fx-prompt-text-fill: #6d28d9;" +
                "-fx-border-color: #f59e0b; -fx-border-radius: 4px; -fx-background-radius: 4px;" +
                "-fx-font-family: 'Courier New';");

        Label lblQty = new Label("Cantidad:");
        lblQty.setStyle("-fx-text-fill: #e2d9f3; -fx-font-family: 'Courier New';");

        TextField txtQty = new TextField();
        txtQty.setPromptText("Cantidad a vender...");
        txtQty.setStyle("-fx-background-color: #12002a; -fx-text-fill: #e2d9f3; -fx-prompt-text-fill: #6d28d9;" +
                "-fx-border-color: #f59e0b; -fx-border-radius: 4px; -fx-background-radius: 4px;" +
                "-fx-font-family: 'Courier New';");

        Button btnSell = new Button("💰  Vender");
        String normal = "-fx-pref-width: 200px; -fx-pref-height: 38px; -fx-font-size: 13px;" +
                "-fx-font-family: 'Courier New'; -fx-background-color: #12002a;" +
                "-fx-text-fill: #f59e0b; -fx-border-color: #f59e0b;" +
                "-fx-border-width: 1.5px; -fx-border-radius: 6px; -fx-background-radius: 6px; -fx-cursor: hand;";
        String hover  = "-fx-pref-width: 200px; -fx-pref-height: 38px; -fx-font-size: 13px;" +
                "-fx-font-family: 'Courier New'; -fx-background-color: #b45309;" +
                "-fx-text-fill: #ffffff; -fx-border-color: #f59e0b;" +
                "-fx-border-width: 1.5px; -fx-border-radius: 6px; -fx-background-radius: 6px; -fx-cursor: hand;";
        btnSell.setStyle(normal);
        btnSell.setOnMouseEntered(e -> btnSell.setStyle(hover));
        btnSell.setOnMouseExited(e -> btnSell.setStyle(normal));

        TextArea txtResult = new TextArea();
        txtResult.setEditable(false);
        txtResult.setStyle("-fx-background-color: #12002a; -fx-text-fill: #10b981;" +
                "-fx-border-color: #6d28d9; -fx-font-family: 'Courier New'; -fx-font-size: 13px;");

        btnSell.setOnAction(e -> {
            try {
                String title = txtTitle.getText().trim();
                int qty = Integer.parseInt(txtQty.getText().trim());
                Sale sale = service.sellVideoGame(title, qty);
                txtResult.setText(
                        "✅ VENTA REALIZADA\n\n" +
                                "🆔 ID:            " + sale.getId() + "\n" +
                                "🎮 Juego:         " + sale.getVideoGame().getTitle() + "\n" +
                                "📦 Cantidad:      " + sale.getQuantity() + "\n" +
                                "💲 Precio Unit.:  $" + sale.getUnitPrice() + "\n" +
                                "💰 Total:         $" + sale.getTotal() + "\n" +
                                "📅 Fecha:         " + sale.getSaleDate()
                );
            } catch (IllegalArgumentException ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("⚠ Error en la venta");
                alert.setHeaderText(null);
                alert.setContentText(ex.getMessage());
                alert.showAndWait();
            }
        });

        VBox layout = new VBox(12, lblHeader, lblTitle, txtTitle, lblQty, txtQty, btnSell, txtResult);
        layout.setPadding(new Insets(25));
        layout.setAlignment(Pos.TOP_LEFT);
        layout.setStyle("-fx-background-color: linear-gradient(to bottom, #0a0a0f, #1a0533, #0a0a0f);");

        window.setScene(new Scene(layout, 520, 430));
        window.show();
    }
}