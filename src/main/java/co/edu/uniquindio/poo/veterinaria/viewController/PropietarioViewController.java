package co.edu.uniquindio.poo.veterinaria.viewController;

import co.edu.uniquindio.poo.veterinaria.App.VeterinariaAplication;
import co.edu.uniquindio.poo.veterinaria.controller.PropietarioController;
import co.edu.uniquindio.poo.veterinaria.model.Especie;
import co.edu.uniquindio.poo.veterinaria.model.Mascota;
import co.edu.uniquindio.poo.veterinaria.model.Propietario;
import co.edu.uniquindio.poo.veterinaria.model.Veterinaria;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

public class PropietarioViewController {

    PropietarioController propietarioController;
    ObservableList<Propietario> listPropietarios = FXCollections.observableArrayList();
    Propietario selectedPropietario;

    private VeterinariaAplication veterinariaAplication;

    @FXML // ResourceBundle that was given to the FXMLLoader
    private ResourceBundle resources;

    @FXML // URL location of the FXML file that was given to the FXMLLoader
    private URL location;

    @FXML // fx:id="ColTelefono"
    private TableColumn<Propietario, String> ColTelefono; // Value injected by FXMLLoader

    @FXML // fx:id="ColIentificacion"
    private TableColumn<Mascota, String> ColIentificacion; // Value injected by FXMLLoader

    @FXML // fx:id="txtDireccion"
    private TextField txtDireccion; // Value injected by FXMLLoader

    @FXML // fx:id="txtNombreMascota"
    private TextField txtNombreMascota; // Value injected by FXMLLoader

    @FXML // fx:id="ColNombreMascota"
    private TableColumn<Mascota, String> ColNombreMascota; // Value injected by FXMLLoader

    @FXML // fx:id="selectedBoxEspecie"
    private ComboBox<Especie> selectedBoxEspecie; // Value injected by FXMLLoader

    @FXML // fx:id="txtEdad"
    private TextField txtEdad; // Value injected by FXMLLoader

    @FXML // fx:id="txtCedula"
    private TextField txtCedula; // Value injected by FXMLLoader

    @FXML // fx:id="txtIdentificacion"
    private TextField txtIdentificacion; // Value injected by FXMLLoader

    @FXML // fx:id="txtNombre"
    private TextField txtNombre; // Value injected by FXMLLoader

    @FXML // fx:id="ColEspecie"
    private TableColumn<Mascota, Especie> ColEspecie; // Value injected by FXMLLoader

    @FXML // fx:id="txtTelefono"
    private TextField txtTelefono; // Value injected by FXMLLoader

    @FXML // fx:id="ColCedula"
    private TableColumn<Propietario, String> ColCedula; // Value injected by FXMLLoader

    @FXML // fx:id="ColGmail"
    private TableColumn<Propietario,String> ColGmail; // Value injected by FXMLLoader

    @FXML // fx:id="ColEdad"
    private TableColumn<Mascota,String> ColEdad; // Value injected by FXMLLoader

    @FXML // fx:id="ColNombrePropietario"
    private TableColumn<Propietario, String> ColNombrePropietario; // Value injected by FXMLLoader

    @FXML // fx:id="ColDireccion"
    private TableColumn<Propietario, String> ColDireccion; // Value injected by FXMLLoader
    
    private final ObservableList<Propietario> listaPropietarios = FXCollections.observableArrayList();

    @FXML
    void onAgregarPropietario() {
        crearPropietario(new ActionEvent());
    }

    @FXML
    void crearPropietario(ActionEvent event) {
        try {
            String nombre = txtNombre.getText();
            String cedula = txtCedula.getText();
            String direccion = txtDireccion.getText();
            String telefono = txtTelefono.getText();
            String gmail = txtNombre.getText();
            String nombreMascota = txtNombreMascota.getText();
            Especie especie = selectedBoxEspecie.getValue();
            String edad = txtEdad.getText();
            String identificacion = txtIdentificacion.getText();

            Veterinaria veterinaria = Veterinaria.getInstance();

            Propietario propietario = new Propietario();
            propietario.setNombre(nombre);
            propietario.setId(cedula);
            propietario.setDireccion(direccion);
            propietario.setTelefono(telefono);
            propietario.setGmail(gmail);

            Mascota mascota = new Mascota();
            mascota.setNombre(nombreMascota);
            mascota.setEspecie(especie);
            mascota.setEdad(Integer.parseInt(edad));
            mascota.setIdVeterinaria(identificacion);

            veterinaria.agregarPropietario(propietario, mascota);
            listaPropietarios.add(propietario);

            txtNombre.clear();
            txtCedula.clear();
            txtDireccion.clear();
            txtTelefono.clear();
            txtNombreMascota.clear();
            selectedBoxEspecie.setValue(null);
            txtEdad.clear();
            txtIdentificacion.clear();

        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setHeaderText(null);
            alert.setContentText(e.getMessage());
            alert.show();
        }
    }


    @FXML
        // This method is called by the FXMLLoader when initialization is complete
    void initialize() {
        assert ColTelefono != null : "fx:id=\"ColTelefono\" was not injected: check your FXML file 'Popietario.fxml'.";
        assert ColIentificacion != null : "fx:id=\"ColIentificacion\" was not injected: check your FXML file 'Popietario.fxml'.";
        assert txtDireccion != null : "fx:id=\"txtDireccion\" was not injected: check your FXML file 'Popietario.fxml'.";
        assert txtNombreMascota != null : "fx:id=\"txtNombreMascota\" was not injected: check your FXML file 'Popietario.fxml'.";
        assert ColNombreMascota != null : "fx:id=\"ColNombreMascota\" was not injected: check your FXML file 'Popietario.fxml'.";
        assert selectedBoxEspecie != null : "fx:id=\"selectedBoxEspecie\" was not injected: check your FXML file 'Popietario.fxml'.";
        assert txtEdad != null : "fx:id=\"txtEdad\" was not injected: check your FXML file 'Popietario.fxml'.";
        assert txtCedula != null : "fx:id=\"txtCedula\" was not injected: check your FXML file 'Popietario.fxml'.";
        assert txtIdentificacion != null : "fx:id=\"txtIdentificacion\" was not injected: check your FXML file 'Popietario.fxml'.";
        assert txtNombre != null : "fx:id=\"txtNombre\" was not injected: check your FXML file 'Popietario.fxml'.";
        assert ColEspecie != null : "fx:id=\"ColEspecie\" was not injected: check your FXML file 'Popietario.fxml'.";
        assert txtTelefono != null : "fx:id=\"txtTelefono\" was not injected: check your FXML file 'Popietario.fxml'.";
        assert ColCedula != null : "fx:id=\"ColCedula\" was not injected: check your FXML file 'Popietario.fxml'.";
        assert ColGmail != null : "fx:id=\"ColGmail\" was not injected: check your FXML file 'Popietario.fxml'.";
        assert ColEdad != null : "fx:id=\"ColEdad\" was not injected: check your FXML file 'Popietario.fxml'.";
        assert ColNombrePropietario != null : "fx:id=\"ColNombrePropietario\" was not injected: check your FXML file 'Popietario.fxml'.";
        assert ColDireccion != null : "fx:id=\"ColDireccion\" was not injected: check your FXML file 'Popietario.fxml'.";

    }

    public void setApp(VeterinariaAplication veterinariaAplication) {
        this.veterinariaAplication = veterinariaAplication;
    }
}
