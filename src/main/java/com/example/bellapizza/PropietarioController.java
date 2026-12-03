package com.example.bellapizza;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class PropietarioController {

    // INTERFACES -------------------------------------------------------------------------------------
    String interfazRegister = "register-view.fxml";
    int widthRegister = 600;
    int heightRegister = 400;
    String titleRegister = "Registro de usuario";

    String interfazPrincipal = "principal-view.fxml";
    int widthPrincipal = 600;
    int heightPrincipal = 400;
    String titlePrincipal = "Inicio - Cliente";

    String interfazLogin = "login-view.fxml";
    int widthLogin = 600;
    int heightLogin = 400;
    String titleLogin = "Iniciar sesión";



    @FXML
    public void pulsarVolver(ActionEvent actionEvent) throws IOException {

        cambiarEscena(actionEvent, interfazLogin, widthLogin, heightLogin, titleLogin);
    }





    private void cambiarEscena(ActionEvent actionEvent, String interfaz, int width, int height, String titulo) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(interfaz));
        Scene scene = new Scene(fxmlLoader.load(), width, height);

        Stage stage = (Stage) ((Node)(actionEvent.getSource())).getScene().getWindow();

        stage.setTitle(titulo);
        stage.setScene(scene);
        stage.show();
    }
}
