package com.datasoft.tienda.login;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class LoginController {

    @FXML
    private void ingresar(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/datasoft/tienda/producto/producto-view.fxml")
            );

            Stage stage = new Stage();
            stage.setTitle("Producto");
            stage.setScene(new Scene(loader.load()));
            stage.show();

            // Cerrar ventana login
            Stage actual = (Stage) ((javafx.scene.Node) event.getSource())
                    .getScene().getWindow();
            actual.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
