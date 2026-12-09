package controller;


import dao.ClienteDAO;
import dao.ClienteDAOMySQL;

import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class MainController {

    @FXML private ComboBox<String> cbTipo;
    @FXML private ComboBox<String> cbEstado;
    @FXML private TextField txtDesc;
    @FXML private TextField txtCantSes;
    @FXML private ComboBox<String> cbEscala;
    @FXML private ComboBox<String> cbEdicion;
    @FXML private ComboBox<String> cbFondo;
    @FXML private TextField txtPersonas;
    @FXML private Button btnRegistrar;
    @FXML private Button btnCancelar;
    @FXML private Button btnEditar;
    @FXML private Button btnEliminar;





    private final ClienteDAO dao = new ClienteDAOMySQL();


}
