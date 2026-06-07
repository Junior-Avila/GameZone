package org.example.gamezone.ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import org.example.gamezone.services.VideoGameService;

public class MainMenu {

    private Stage stage;
    private VideoGameService service;
    private VBox view;

    public MainMenu(Stage stage) {
        this.stage = stage;
        this.service = new VideoGameService();
        buildView();
    }

    private void buildView() {
        Label title = new Label("⚡ GAMEZONE ⚡");
        title.setStyle(
                "-fx-font-size: 42px; -fx-font-weight: bold;" +
                        "-fx-font-family: 'Courier New';" +
                        "-fx-text-fill: linear-gradient(to right, #a855f7, #3b82f6);"
        );
        DropShadow glow = new DropShadow();
        glow.setColor(Color.web("#a855f7"));
        glow.setRadius(30);
        glow.setSpread(0.3);
        title.setEffect(glow);

        Label subtitle = new Label("▸ SISTEMA DE GESTIÓN DE VIDEOJUEGOS ◂");
        subtitle.setStyle(
                "-fx-font-size: 13px; -fx-text-fill: #818cf8;" +
                        "-fx-font-family: 'Courier New'; -fx-letter-spacing: 3px;"
        );

        Label divider = new Label("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        divider.setStyle("-fx-text-fill: #3b82f6; -fx-font-size: 12px;");

        Button btnCrud     = createButton("🗂", "Gestionar Videojuegos", "#a855f7", "#7c3aed");
        Button btnList     = createButton("📋", "Listar Videojuegos",    "#3b82f6", "#1d4ed8");
        Button btnSearch   = createButton("🔍", "Buscar por Título",     "#06b6d4", "#0e7490");
        Button btnPlatform = createButton("🎮", "Buscar por Plataforma", "#10b981", "#047857");
        Button btnSell     = createButton("💰", "Realizar Venta",        "#f59e0b", "#b45309");
        Button btnSales    = createButton("📊", "Mostrar Ventas",        "#ec4899", "#be185d");
        Button btnExit     = createButton("🚪", "Salir",                 "#ef4444", "#b91c1c");

        btnCrud.setOnAction(e -> new CrudView(stage, service).show());
        btnList.setOnAction(e -> new ListGamesView(stage, service).show());
        btnSearch.setOnAction(e -> new SearchTitleView(stage, service).show());
        btnPlatform.setOnAction(e -> new SearchPlatformView(stage, service).show());
        btnSell.setOnAction(e -> new SellView(stage, service).show());
        btnSales.setOnAction(e -> new SalesView(stage, service).show());
        btnExit.setOnAction(e -> stage.close());

        VBox buttons = new VBox(10, btnCrud, btnList, btnSearch, btnPlatform, btnSell, btnSales, btnExit);
        buttons.setAlignment(Pos.CENTER);

        view = new VBox(15, title, subtitle, divider, buttons);
        view.setAlignment(Pos.CENTER);
        view.setPadding(new Insets(50));
        view.setStyle("-fx-background-color: linear-gradient(to bottom, #0a0a0f, #1a0533, #0a0a0f);");
    }

    private Button createButton(String icon, String text, String colorNormal, String colorHover) {
        Button btn = new Button(icon + "  " + text);
        String normal =
                "-fx-pref-width: 350px; -fx-pref-height: 45px; -fx-font-size: 15px;" +
                        "-fx-font-family: 'Courier New'; -fx-background-color: #12002a;" +
                        "-fx-text-fill: " + colorNormal + "; -fx-border-color: " + colorNormal + ";" +
                        "-fx-border-width: 1.5px; -fx-border-radius: 6px; -fx-background-radius: 6px;" +
                        "-fx-cursor: hand;";
        String hover =
                "-fx-pref-width: 350px; -fx-pref-height: 45px; -fx-font-size: 15px;" +
                        "-fx-font-family: 'Courier New'; -fx-background-color: " + colorHover + ";" +
                        "-fx-text-fill: #ffffff; -fx-border-color: " + colorNormal + ";" +
                        "-fx-border-width: 1.5px; -fx-border-radius: 6px; -fx-background-radius: 6px;" +
                        "-fx-cursor: hand;";

        DropShadow shadow = new DropShadow();
        shadow.setColor(Color.web(colorNormal));
        shadow.setRadius(15);
        shadow.setSpread(0.1);

        btn.setStyle(normal);
        btn.setOnMouseEntered(e -> { btn.setStyle(hover); btn.setEffect(shadow); });
        btn.setOnMouseExited(e -> { btn.setStyle(normal); btn.setEffect(null); });
        return btn;
    }

    public VBox getView() {
        return view;
    }
}