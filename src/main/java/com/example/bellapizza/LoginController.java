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

public class LoginController {

    // ATRIBUTOS --------------------------------------------------------------------------------------
    @FXML private TextField tfUsuario;
    @FXML private PasswordField tfContrasenha;

    @FXML private Label lblError;
    @FXML private Label icono1;
    @FXML private Label icono2;

    private final UsuarioDAO usuarioDAO = new UsuarioDAO(new ConexionBD());



    // INTERFACES -------------------------------------------------------------------------------------
    String interfazRegister = "register-view.fxml";
    int widthRegister = 600;
    int heightRegister = 400;
    String titleRegister = "Registro de usuario";

    String interfazPrincipal = "principal-view.fxml";
    int widthPrincipal = 600;
    int heightPrincipal = 400;
    String titlePrincipal = "Inicio - Cliente";

    String interfazPropietario = "propietario-view.fxml";
    int widthPropietario = 600;
    int heightPropietario = 400;
    String titlePropietario = "Inicio - Propietario";



    // MÉTODOS ----------------------------------------------------------------------------------------
    @FXML
    public void initialize() {
        icono1.setGraphic(crearIcono(FontAwesomeSolid.USER));
        icono2.setGraphic(crearIcono(FontAwesomeSolid.LOCK));
    }

    @FXML
    public void pulsarIniciarSesion(ActionEvent actionEvent) throws SQLException, IOException {

        String usuario = tfUsuario.getText();
        String pass = tfContrasenha.getText();

        UsuarioEntity ue = new UsuarioEntity();

        ue.setUsuario(usuario);
        ue.setContrasenha(pass);


        // Si los datos son correctos
        if (comprobarDatos(ue)) {

            // Si es propietario, cambia a la interfaz de propietario
            if (usuarioDAO.esPropietario(ue)) {

                cambiarEscena(actionEvent, interfazPropietario, widthPropietario, heightPropietario, titlePropietario);

            } else {

                cambiarEscena(actionEvent, interfazPrincipal, widthPrincipal, heightPrincipal, titlePrincipal);
            }
        } else {

            lblError.setText("Usuario o contraseña incorrectos");

            tfUsuario.clear();
            tfContrasenha.clear();
        }
    }

    @FXML
    public void pulsarRegister(ActionEvent actionEvent) throws IOException {

        cambiarEscena(actionEvent, interfazRegister, widthRegister, heightRegister, titleRegister);
    }





    private boolean comprobarDatos(UsuarioEntity ue) throws SQLException {

        boolean datosOk = false;

        // Si hay datos que recoger, comprueba
        if (!tfUsuario.getText().isEmpty() && !tfContrasenha.getText().isEmpty()) {

            datosOk = usuarioDAO.existeUsuario(ue);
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
