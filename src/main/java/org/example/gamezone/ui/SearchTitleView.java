package org.example.gamezone.ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.example.gamezone.entities.VideoGame;
import org.example.gamezone.services.VideoGameService;

public class SearchTitleView {

    private Stage stage;
    private VideoGameService service;

    public SearchTitleView(Stage stage, VideoGameService service) {
        this.stage = stage;
        this.service = service;
    }

    public void show() {
        Stage window = new Stage();
        window.setTitle("🔍 Buscar por Título");

        Label lblHeader = new Label("🔍 BUSCAR VIDEOJUEGO POR TÍTULO");
        lblHeader.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #06b6d4; -fx-font-family: 'Courier New';");

        Label lbl = new Label("Ingrese el título:");
        lbl.setStyle("-fx-text-fill: #e2d9f3; -fx-font-family: 'Courier New';");

        TextField txtTitle = new TextField();
        txtTitle.setPromptText("Título del videojuego...");
        txtTitle.setStyle("-fx-background-color: #12002a; -fx-text-fill: #e2d9f3; -fx-prompt-text-fill: #6d28d9;" +
                "-fx-border-color: #06b6d4; -fx-border-radius: 4px; -fx-background-radius: 4px;" +
                "-fx-font-family: 'Courier New';");

        Button btnSearch = new Button("🔍  Buscar");
        String normal = "-fx-pref-width: 200px; -fx-pref-height: 38px; -fx-font-size: 13px;" +
                "-fx-font-family: 'Courier New'; -fx-background-color: #12002a;" +
                "-fx-text-fill: #06b6d4; -fx-border-color: #06b6d4;" +
                "-fx-border-width: 1.5px; -fx-border-radius: 6px; -fx-background-radius: 6px; -fx-cursor: hand;";
        String hover  = "-fx-pref-width: 200px; -fx-pref-height: 38px; -fx-font-size: 13px;" +
                "-fx-font-family: 'Courier New'; -fx-background-color: #0e7490;" +
                "-fx-text-fill: #ffffff; -fx-border-color: #06b6d4;" +
                "-fx-border-width: 1.5px; -fx-border-radius: 6px; -fx-background-radius: 6px; -fx-cursor: hand;";
        btnSearch.setStyle(normal);
        btnSearch.setOnMouseEntered(e -> btnSearch.setStyle(hover));
        btnSearch.setOnMouseExited(e -> btnSearch.setStyle(normal));

        TextArea txtResult = new TextArea();
        txtResult.setEditable(false);
        txtResult.setStyle("-fx-background-color: #12002a; -fx-text-fill: #a855f7;" +
                "-fx-border-color: #6d28d9; -fx-font-family: 'Courier New'; -fx-font-size: 13px;");

        btnSearch.setOnAction(e -> {
            String title = txtTitle.getText().trim();
            VideoGame game = service.findByTitle(title);
            if (game != null) {
                txtResult.setText(
                        "✅ Videojuego encontrado:\n\n" +
                                "🎮 Título:     " + game.getTitle() + "\n" +
                                "💰 Precio:     $" + game.getPrice() + "\n" +
                                "🖥  Plataforma: " + game.getPlatform() + "\n" +
                                "📦 Stock:      " + game.getStock() + "\n" +
                                "🎭 Género:     " + game.getGenre() + "\n" +
                                "💲 Precio Final: $" + game.calculateFinalPrice()
                );
            } else {
                txtResult.setText("❌ No se encontró ningún videojuego con ese título.");
            }
        });

        VBox layout = new VBox(12, lblHeader, lbl, txtTitle, btnSearch, txtResult);
        layout.setPadding(new Insets(25));
        layout.setAlignment(Pos.TOP_LEFT);
        layout.setStyle("-fx-background-color: linear-gradient(to bottom, #0a0a0f, #1a0533, #0a0a0f);");

        window.setScene(new Scene(layout, 520, 380));
        window.show();
    }
}