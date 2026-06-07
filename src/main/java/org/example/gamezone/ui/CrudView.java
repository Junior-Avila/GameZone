package org.example.gamezone.ui;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import org.example.gamezone.entities.DigitalVideogame;
import org.example.gamezone.entities.PhysicalVideogame;
import org.example.gamezone.entities.VideoGame;
import org.example.gamezone.services.VideoGameService;

import java.util.List;

public class CrudView {

    private Stage stage;
    private VideoGameService service;
    private TableView<VideoGame> table;

    public CrudView(Stage stage, VideoGameService service) {
        this.stage = stage;
        this.service = service;
    }

    public void show() {
        Stage window = new Stage();
        window.setTitle("🗂 Gestionar Videojuegos");

        // Tabla
        table = new TableView<>();
        table.setStyle("-fx-background-color: #12002a; -fx-text-fill: #a855f7; -fx-border-color: #a855f7;");

        TableColumn<VideoGame, String> colTitle = new TableColumn<>("Título");
        colTitle.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getTitle()));

        TableColumn<VideoGame, String> colPrice = new TableColumn<>("Precio");
        colPrice.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty("$" + data.getValue().getPrice()));

        TableColumn<VideoGame, String> colPlatform = new TableColumn<>("Plataforma");
        colPlatform.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getPlatform()));

        TableColumn<VideoGame, String> colStock = new TableColumn<>("Stock");
        colStock.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(String.valueOf(data.getValue().getStock())));

        TableColumn<VideoGame, String> colType = new TableColumn<>("Tipo");
        colType.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(
                data.getValue() instanceof DigitalVideogame ? "Digital" : "Físico"));

        for (TableColumn<VideoGame, String> col : List.of(colTitle, colPrice, colPlatform, colStock, colType)) {
            col.setStyle("-fx-text-fill: #a855f7; -fx-font-family: 'Courier New';");
        }

        table.getColumns().addAll(colTitle, colPrice, colPlatform, colStock, colType);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        refreshTable();

        // Formulario
        TextField txtTitle    = styledField("Título");
        TextField txtPrice    = styledField("Precio");
        TextField txtPlatform = styledField("Plataforma");
        TextField txtStock    = styledField("Stock");
        TextField txtGenre    = styledField("Género");

        ComboBox<String> cbType = new ComboBox<>();
        cbType.getItems().addAll("Digital", "Físico");
        cbType.setPromptText("Tipo de juego");
        cbType.setStyle("-fx-background-color: #12002a; -fx-text-fill: #a855f7; -fx-border-color: #6d28d9; -fx-font-family: 'Courier New';");

        TextField txtExtra1 = styledField("SizeGB / Condición");
        TextField txtExtra2 = styledField("Download Platform / Distribuidor");

        Button btnAdd    = styledButton("➕  Agregar",   "#10b981", "#047857");
        Button btnUpdate = styledButton("✏️  Actualizar", "#3b82f6", "#1d4ed8");
        Button btnDelete = styledButton("🗑  Eliminar",  "#ef4444", "#b91c1c");

        btnAdd.setOnAction(e -> {
            try {
                VideoGame game = buildGame(txtTitle, txtPrice, txtPlatform, txtStock, txtGenre, cbType, txtExtra1, txtExtra2);
                service.addVideoGame(game, cbType.getValue());
                refreshTable();
            } catch (Exception ex) { showAlert(ex.getMessage()); }
        });

        btnDelete.setOnAction(e -> {
            VideoGame selected = table.getSelectionModel().getSelectedItem();
            if (selected != null) { service.deleteVideoGame(selected.getTitle()); refreshTable(); }
            else showAlert("Selecciona un videojuego para eliminar.");
        });

        btnUpdate.setOnAction(e -> {
            VideoGame selected = table.getSelectionModel().getSelectedItem();
            if (selected != null) {
                try {
                    VideoGame game = buildGame(txtTitle, txtPrice, txtPlatform, txtStock, txtGenre, cbType, txtExtra1, txtExtra2);
                    service.updateVideoGame(selected.getTitle(), game, cbType.getValue());
                    refreshTable();
                } catch (Exception ex) { showAlert(ex.getMessage()); }
            } else showAlert("Selecciona un videojuego para actualizar.");
        });

        Label formTitle = new Label("🎮 DATOS DEL JUEGO");
        formTitle.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #a855f7; -fx-font-family: 'Courier New';");

        VBox form = new VBox(8, formTitle, txtTitle, txtPrice, txtPlatform, txtStock, txtGenre, cbType, txtExtra1, txtExtra2, btnAdd, btnUpdate, btnDelete);
        form.setPadding(new Insets(15));
        form.setStyle("-fx-background-color: #1a0533; -fx-border-color: #6d28d9; -fx-border-width: 1px; -fx-border-radius: 8px; -fx-background-radius: 8px;");
        form.setMinWidth(280);

        HBox layout = new HBox(15, table, form);
        layout.setPadding(new Insets(20));
        layout.setStyle("-fx-background-color: linear-gradient(to bottom, #0a0a0f, #1a0533, #0a0a0f);");

        window.setScene(new Scene(layout, 950, 520));
        window.show();
    }

    private VideoGame buildGame(TextField txtTitle, TextField txtPrice, TextField txtPlatform,
                                TextField txtStock, TextField txtGenre, ComboBox<String> cbType,
                                TextField txtExtra1, TextField txtExtra2) {
        String title    = txtTitle.getText().trim();
        double price    = Double.parseDouble(txtPrice.getText().trim());
        String platform = txtPlatform.getText().trim();
        int stock       = Integer.parseInt(txtStock.getText().trim());
        String genre    = txtGenre.getText().trim();
        String type     = cbType.getValue();

        if ("Digital".equals(type)) {
            double sizeGB = Double.parseDouble(txtExtra1.getText().trim());
            return new DigitalVideogame(title, price, platform, stock, genre, sizeGB, txtExtra2.getText().trim());
        } else {
            return new PhysicalVideogame(title, price, platform, stock, genre, txtExtra1.getText().trim(), txtExtra2.getText().trim());
        }
    }

    private void refreshTable() {
        table.setItems(FXCollections.observableArrayList(service.getAllVideoGames()));
    }

    private TextField styledField(String prompt) {
        TextField tf = new TextField();
        tf.setPromptText(prompt);
        tf.setStyle("-fx-background-color: #12002a; -fx-text-fill: #e2d9f3; -fx-prompt-text-fill: #6d28d9;" +
                "-fx-border-color: #6d28d9; -fx-border-radius: 4px; -fx-background-radius: 4px;" +
                "-fx-font-family: 'Courier New';");
        return tf;
    }

    private Button styledButton(String text, String color, String hover) {
        Button btn = new Button(text);
        String normal = "-fx-pref-width: 240px; -fx-pref-height: 38px; -fx-font-size: 13px;" +
                "-fx-font-family: 'Courier New'; -fx-background-color: #12002a;" +
                "-fx-text-fill: " + color + "; -fx-border-color: " + color + ";" +
                "-fx-border-width: 1.5px; -fx-border-radius: 6px; -fx-background-radius: 6px; -fx-cursor: hand;";
        String hoverStyle = "-fx-pref-width: 240px; -fx-pref-height: 38px; -fx-font-size: 13px;" +
                "-fx-font-family: 'Courier New'; -fx-background-color: " + hover + ";" +
                "-fx-text-fill: #ffffff; -fx-border-color: " + color + ";" +
                "-fx-border-width: 1.5px; -fx-border-radius: 6px; -fx-background-radius: 6px; -fx-cursor: hand;";
        btn.setStyle(normal);
        btn.setOnMouseEntered(e -> btn.setStyle(hoverStyle));
        btn.setOnMouseExited(e -> btn.setStyle(normal));
        return btn;
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("⚠ Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}