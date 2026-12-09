package com.example.bellapizza;

import com.example.bellapizza.dao.UsuarioDAO;
import com.example.bellapizza.entities.UsuarioEntity;
import com.example.bellapizza.util.ConexionBD;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;
import org.kordamp.ikonli.javafx.FontIcon;

import java.io.IOException;
import java.sql.SQLException;

public class RegisterController {

    // ATRIBUTOS --------------------------------------------------------------------------------------
    @FXML private TextField tfNombreApellidos;
    @FXML private TextField tfUsuario;
    @FXML private TextField tfEmail;
    @FXML private PasswordField tfContrasenha;
    @FXML private PasswordField tfConfContrasenha;

    @FXML private Label lblError;
    @FXML private Label icono1;
    @FXML private Label icono2;
    @FXML private Label icono3;
    @FXML private Label icono4;
    @FXML private Label icono5;

    private final UsuarioDAO usuarioDAO = new UsuarioDAO(new ConexionBD());



    // INTERFACES -------------------------------------------------------------------------------------
    String interfazLogin = "login-view.fxml";
    int widthLogin = 600;
    int heightLogin = 400;
    String titleLogin = "Iniciar sesión";




    // MÉTODOS ----------------------------------------------------------------------------------------
    @FXML
    public void initialize() {
        icono1.setGraphic(crearIcono(FontAwesomeSolid.USER));
        icono2.setGraphic(crearIcono(FontAwesomeSolid.USER));
        icono3.setGraphic(crearIcono(FontAwesomeSolid.ENVELOPE));
        icono4.setGraphic(crearIcono(FontAwesomeSolid.LOCK));
        icono5.setGraphic(crearIcono(FontAwesomeSolid.LOCK));
    }

    @FXML
    public void pulsarVolverAlLogin(ActionEvent actionEvent) throws IOException {

        cambiarEscena(actionEvent, interfazLogin, widthLogin, heightLogin, titleLogin);
    }

    @FXML
    public void pulsarRegistrarse(ActionEvent actionEvent) throws IOException, SQLException {

        UsuarioEntity ue = new UsuarioEntity(); // hola


    }




    private boolean comprobarDatos() throws SQLException {

        String nombre = tfNombreApellidos.getText();
        String usuario = tfUsuario.getText();
        String email = tfEmail.getText();
        String pass1 = tfContrasenha.getText();
        String pass2 = tfConfContrasenha.getText();

        boolean datosOk = false;

        // Si los datos tienen la longitud adecuada, comprueba
        if (nombre.length() <= 100 && usuario.length() <= 50 && email.length() < 100 && pass1.length() < 20 && pass1.equals(pass2)) {

            UsuarioEntity ue = new UsuarioEntity();

            ue.setUsuario(usuario);

            // Si no existe el usuario introducido, devuelve true
            datosOk = !usuarioDAO.existeUsuario(ue);
        }

        return datosOk;
    }

    private FontIcon crearIcono(FontAwesomeSolid tipo) {
        FontIcon icono = new FontIcon(tipo);
        icono.setIconSize(20);
        icono.setIconColor(Color.GREY);
        return icono;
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
