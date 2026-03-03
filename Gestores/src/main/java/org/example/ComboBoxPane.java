package org.example;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;

public class ComboBoxPane implements Initializable {

    @FXML
    private ComboBox<String> ComboBox;

    private Stage ventana2;

    private Map<String, Parent> cachePaneles = new HashMap<>();

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        ComboBox.getItems().addAll("AnchorPane", "BorderPane",  "FlowPane","GridPane", "HBox", "StackPane",
                  "TilePane", "VBox");

        ComboBox.setOnAction(event -> {
            String seleccion = ComboBox.getSelectionModel().getSelectedItem();
            if (seleccion != null) {
                segventana(seleccion);
            }
        });
    }

    private void segventana(String seleccion) {
        try {
            Parent panel = obtenerPanel(seleccion);

            Stage ventanaPrincipal = (Stage) ComboBox.getScene().getWindow();

            if (ventana2 == null) {
                ventana2 = new Stage();
                ventana2.setTitle("Organización en: " + seleccion);

                Scene scene = new Scene(panel);
                ventana2.setScene(scene);

                ventana2.setX(ventanaPrincipal.getX() + ventanaPrincipal.getWidth());
                ventana2.setY(ventanaPrincipal.getY());

                ventana2.setOnCloseRequest(e -> ventana2 = null);

                ventana2.show();
            } else {
                ventana2.getScene().setRoot(panel);
                ventana2.toFront();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private Parent obtenerPanel(String seleccion) throws IOException {
        Parent panel = cachePaneles.get(seleccion);

        if (panel == null) {
            String fxmlPath = obtenerRutaFXML(seleccion);
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            panel = loader.load();

            cachePaneles.put(seleccion, panel);

        } else {
        }

        return panel;
    }

    private String obtenerRutaFXML(String seleccion) {
        switch (seleccion) {
            case "BorderPane": return "/BorderPane.fxml";
            case "AnchorPane": return "/AnchorPane.fxml";
            case "FlowPane": return "/FlowPane.fxml";
            case "GridPane": return "/GridPane.fxml";
            case "HBox": return "/HBox.fxml";
            case "StackPane": return "/StackPane.fxml";
            case "TilePane": return "/TilePane.fxml";
            case "VBox": return "/VBox.fxml";
            default: return "/default.fxml";


        }
    }
}