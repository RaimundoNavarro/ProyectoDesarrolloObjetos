package controller;


import dao.ClienteDAO;
import dao.ClienteDAOMySQL;
import dao.ReservaDAO;
import dao.ReservaDAOMySQL;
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
import modelo.Producto;
import modelo.ReservaFoto;
import modelo.Retrato;

import java.sql.SQLException;
import java.util.Locale;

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

    @FXML private TableView<ReservaFoto> tabla;
    @FXML private TableColumn<ReservaFoto, Integer> colCodigo;
    @FXML private TableColumn<ReservaFoto, String> colTipo;
    @FXML private TableColumn<ReservaFoto, String> colDesc;
    @FXML private TableColumn<ReservaFoto, Integer> colCantSes;
    @FXML private TableColumn<ReservaFoto, Integer> colEstado;
    @FXML private TableColumn<ReservaFoto, String> colCosto;

    private final ReservaDAO dao = new ReservaDAOMySQL();

    private static final Locale LOCALE_CL = Locale.forLanguageTag("es-CL");

    private ReservaFoto enEdicion;

    @FXML
    private void initialize() {
        cbTipo.setItems(FXCollections.observableArrayList(Retrato.TIPO, Producto.TIPO));
        cbTipo.valueProperty().addListener((obs, anterior, actual) -> actualizarCamposPorTipo());

        colTipo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCodigo()));
        colTipo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTipo()));
        colDesc.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getDescripcion()));
        colTipo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getEstado()));
        colCantSes.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getCantSesiones()));
        colCosto.setCellValueFactory(c ->
                new SimpleStringProperty(formatearCosto(c.getValue().calcularValor())));
        tabla.setPlaceholder(new Label("No hay tratamientos para mostrar."));
        cbEstado.setItems(FXCollections.observableArrayList(
                "Pendiente",
                "En proceso",
                "Finalizada"
        ));
        cbEscala.setItems(FXCollections.observableArrayList(
                "pequeña",
                "grande"
        ));
        cbEdicion.setItems(FXCollections.observableArrayList(
                "basica",
                "avanzada"
        ));

        // Fondo
        cbFondo.setItems(FXCollections.observableArrayList(
                "simple",
                "especial"
        ));
        limpiarFormulario();
        cargarTabla();
    }

    private void actualizarCamposPorTipo() {
        boolean esTipo1 = Retrato.TIPO.equals(cbTipo.getValue());
        boolean esTipo2 = Producto.TIPO.equals(cbTipo.getValue());
        txtPersonas.setDisable(!esTipo1);
        cbFondo.setDisable(!esTipo1);
        cbEscala.setDisable(!esTipo2);
        cbEdicion.setDisable(!esTipo2);

    }

    @FXML
    private void onRegistrar() {
        if (!hayDao()) {
            return;
        }
        ReservaFoto reservaFoto;
        try {
            reservaFoto = crearDesdeFormulario();
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return;
        }

        try {
            if (enEdicion == null) {
                dao.insertar(reservaFoto);
                cargarTabla();
                limpiarFormulario();
                System.out.println(" registrado correctamente.");
            } else {
                reservaFoto.setCodigo(enEdicion.getCodigo());
                dao.actualizar(reservaFoto);
                cargarTabla();
                limpiarFormulario();
                System.out.println(" actualizado correctamente.");
            }
        } catch (IllegalArgumentException | SQLException e) {
            System.out.println((e.getMessage()));
        }
    }

    private ReservaFoto crearDesdeFormulario() {
        String tipo = cbTipo.getValue();
        String estado = cbEstado.getValue();
        String fondo = cbFondo.getValue();
        String edicion = cbEdicion.getValue();
        String escala = cbEscala.getValue();

        if (tipo == null) {
            throw new IllegalArgumentException("Selecciona el tipo.");
        }
        String descripcion = txtDesc.getText();
        int sesiones = leerEntero(txtCantSes.getText(), "Sesiones: debe ser un número entero.");
        int personas = leerEntero(txtPersonas.getText(), "Personas: debe ser un número entero.");

        if (Retrato.TIPO.equals(tipo)) {
            return new Retrato("001",descripcion, sesiones, estado, "", personas, fondo);
        }
        return new Producto("001",descripcion, sesiones, estado, "", edicion, escala);
    }


    private void limpiarFormulario() {
        cbTipo.setDisable(false);
        cbTipo.setValue(null);
        txtDesc.clear();
        txtCantSes.clear();
        txtPersonas.clear();
        btnRegistrar.setText("Registrar");
        btnCancelar.setDisable(true);
        actualizarCamposPorTipo();
        tabla.getSelectionModel().clearSelection();
    }

    private void cargarTabla() {
        if (!hayDao()) {
            tabla.getItems().clear();
            return;
        }
        try {
            tabla.setItems(FXCollections.observableArrayList(dao.listar()));
        } catch (IllegalArgumentException | SQLException e) {
            tabla.getItems().clear();
            System.out.println("Error" + e);
        }
    }

    private boolean hayDao() {
        if (dao == null) {
            System.out.println("Error");
            return false;
        }
        return true;
    }

    private int leerEntero(String texto, String mensajeError) {
        try {
            return Integer.parseInt(texto.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(mensajeError);
        }
    }

    private String formatearCosto(double costo) {
        return String.format(LOCALE_CL, "$%,.0f", costo);
    }

}
