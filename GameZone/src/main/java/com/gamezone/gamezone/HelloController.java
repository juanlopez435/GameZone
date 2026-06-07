package com.gamezone.gamezone;

import com.gamezone.gamezone.model.DigitalVideoGame;
import com.gamezone.gamezone.model.PhysicalVideoGame;
import com.gamezone.gamezone.model.Sale;
import com.gamezone.gamezone.model.VideoGame;
import com.gamezone.gamezone.service.VideoGameService;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class HelloController {

    @FXML
    private TextField txtTitle;

    @FXML
    private TextField txtPlatform;

    @FXML
    private TextField txtPrice;

    @FXML
    private TextField txtStock;

    @FXML
    private TextField txtQuantity;

    @FXML
    private TextField txtExtra;

    @FXML
    private TextArea txtArea;

    private final VideoGameService service = new VideoGameService();

    // =====================
    // AGREGAR VIDEOJUEGO
    // =====================
    @FXML
    public void addGame() {

        try {

            String title = txtTitle.getText();
            String platform = txtPlatform.getText();
            double price = Double.parseDouble(txtPrice.getText());
            int stock = Integer.parseInt(txtStock.getText());
            String extra = txtExtra.getText();

            VideoGame game;

            if (extra.equalsIgnoreCase("true") ||
                    extra.equalsIgnoreCase("false")) {

                game = new PhysicalVideoGame(
                        title,
                        platform,
                        price,
                        stock,
                        Boolean.parseBoolean(extra)
                );

            } else {

                game = new DigitalVideoGame(
                        title,
                        platform,
                        price,
                        stock,
                        Double.parseDouble(extra)
                );
            }

            service.addVideoGame(game);

            showGames();

        } catch (Exception e) {
            showError(e);
        }
    }

    // =====================
    // MOSTRAR VIDEOJUEGOS
    // =====================
    @FXML
    public void showGames() {

        StringBuilder sb = new StringBuilder();

        for (VideoGame g : service.getAllVideoGames()) {
            sb.append(g).append("\n");
        }

        txtArea.setText(sb.toString());
    }

    // =====================
    // BUSCAR POR TITULO
    // =====================
    @FXML
    public void searchByTitle() {

        VideoGame game =
                service.findByTitle(txtTitle.getText());

        if (game == null) {
            txtArea.setText("Videojuego no encontrado");
            return;
        }

        txtArea.setText(game.toString());
    }

    // =====================
    // BUSCAR POR PLATAFORMA
    // =====================
    @FXML
    public void searchByPlatform() {

        StringBuilder sb = new StringBuilder();

        for (VideoGame game :
                service.findByPlatform(txtPlatform.getText())) {

            sb.append(game).append("\n");
        }

        if (sb.length() == 0) {
            sb.append("No existen videojuegos para esa plataforma");
        }

        txtArea.setText(sb.toString());
    }

    // =====================
    // ELIMINAR VIDEOJUEGO
    // =====================
    @FXML
    public void deleteGame() {

        boolean deleted =
                service.deleteVideoGame(txtTitle.getText());

        if (deleted) {
            showGames();
        } else {
            txtArea.setText("Videojuego no encontrado");
        }
    }

    // =====================
    // VENDER VIDEOJUEGO
    // =====================
    @FXML
    public void sellGame() {

        try {

            String title = txtTitle.getText();

            int quantity =
                    Integer.parseInt(txtQuantity.getText());

            VideoGame game =
                    service.findByTitle(title);

            if (game == null) {
                throw new Exception("El videojuego no existe");
            }

            double total =
                    service.sellVideoGame(title, quantity);

            txtArea.setText(
                    "VENTA REALIZADA\n\n" +
                            "Tipo: " + game.getClass().getSimpleName() + "\n" +
                            "Titulo: " + game.getTitle() + "\n" +
                            "Plataforma: " + game.getPlatform() + "\n" +
                            "Cantidad: " + quantity + "\n" +
                            "Total vendido: $" + total +
                            "\n\nINVENTARIO ACTUAL:\n"
            );

            for (VideoGame g : service.getAllVideoGames()) {
                txtArea.appendText(g + "\n");
            }

        } catch (Exception e) {
            showError(e);
        }
    }

    // =====================
    // MOSTRAR VENTAS
    // =====================
    @FXML
    public void showSales() {

        StringBuilder sb = new StringBuilder();

        for (Sale sale : service.getSales()) {
            sb.append(sale).append("\n");
        }

        if (sb.length() == 0) {
            sb.append("No existen ventas registradas");
        }

        txtArea.setText(sb.toString());
    }

    // =====================
    // ALERTA ERROR
    // =====================
    private void showError(Exception e) {

        Alert alert =
                new Alert(Alert.AlertType.ERROR);

        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(e.getMessage());

        alert.showAndWait();
    }
}