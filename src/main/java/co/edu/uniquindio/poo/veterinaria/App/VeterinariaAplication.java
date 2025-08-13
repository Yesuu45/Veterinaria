package co.edu.uniquindio.poo.veterinaria.App;

import co.edu.uniquindio.poo.veterinaria.model.Especie;
import co.edu.uniquindio.poo.veterinaria.model.Mascota;
import co.edu.uniquindio.poo.veterinaria.model.Propietario;
import co.edu.uniquindio.poo.veterinaria.viewController.ControladorPrincipal;
import co.edu.uniquindio.poo.veterinaria.model.Veterinaria;
import co.edu.uniquindio.poo.veterinaria.viewController.PropietarioViewController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;

public class VeterinariaAplication extends Application {

    private Stage primaryStage;
    public static Veterinaria veterinaria = Veterinaria.getInstance();

    @Override
    public void start(Stage primaryStage) throws IOException {
        this.primaryStage = primaryStage;
        this.primaryStage.setTitle("Gestion de Clientes");
        openViewPrincipal();
    }

    private void openViewPrincipal() {
        inicializarData();
        try {
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(Application.class.getResource("primary.fxml"));
            javafx.scene.layout.VBox rootLayout = (javafx.scene.layout.VBox) loader.load();
            ControladorPrincipal controladorPrincipal = loader.getController();
            controladorPrincipal.inicializarVeterinaria(veterinaria);

            Scene scene = new Scene(rootLayout);
            primaryStage.setScene(scene);
            primaryStage.show();
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch();
    }

    public void openCrudPropietario() {
        try {
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(Application.class.getResource("crudCliente.fxml"));
            AnchorPane rootLayout = (AnchorPane) loader.load();
            PropietarioViewController propietarioViewController = loader.getController();
            propietarioViewController.setApp(this);

            Scene scene = new Scene(rootLayout);
            primaryStage.setScene(scene);
            primaryStage.show();
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }

    //servicios
    public void inicializarData() {
        Propietario propietario = new Propietario();
        propietario.setNombre("Juan");
        propietario.setId("123");
        propietario.setDireccion("Calle 123");
        propietario.setTelefono("3121234567");
        propietario.setGmail("juan@gmail.com");

        Mascota mascota = new Mascota();
        mascota.setNombre("Firulais");
        mascota.setEdad(5);
        mascota.setEspecie(Especie.PERRO);
        mascota.setIdVeterinaria("001");

        try {
            veterinaria.agregarPropietario(propietario, mascota);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}