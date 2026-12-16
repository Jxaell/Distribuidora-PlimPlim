package cl.duoc.distribuidoraplimplim.controller;

import cl.duoc.distribuidoraplimplim.dao.PersistenciaException;
import cl.duoc.distribuidoraplimplim.dao.DistribuidoraDao;
import cl.duoc.distribuidoraplimplim.models.*;


import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import java.sql.SQLException;

public class DistribuidoraController {
    @FXML private TableView<Producto> tablaProductos;
    @FXML private TableColumn<Producto, String> colTipo;
    @FXML private TableColumn<Producto, Integer> colID;
    @FXML private TableColumn<Producto, String> colNombre;
    @FXML private TableColumn<Producto, Integer> colCantidad;
    @FXML private TableColumn<Producto, Integer> colPrecio;
    @FXML private TableColumn<Producto, Integer> colPrecioFinal;
    @FXML private TableColumn<Producto, String> colRutProveedor;
    @FXML private TableColumn<Producto, String> colProveedor;


    @FXML private ComboBox cmbTipo;
    @FXML private TextField TxtNombre;
    @FXML private TextField TxtPrecio;
    @FXML private TextField TxtCantidad;
    @FXML private TextField TxtTipoPiso;
    @FXML private TextField TxtMLProducto;
    @FXML private TextField TxtTipoCuidado;
    @FXML private TextField TxtMLProducto2;
    @FXML private TextField TxtUnidades;
    @FXML private CheckBox CHKDesechable;
    @FXML private TextField TxtRut;
    @FXML private TextField TxtNombreP;
    @FXML private Label lblEstado;


    private final DistribuidoraDao distribuidoraDao = new DistribuidoraDao();
    private final ObservableList<Producto> listaProductos = FXCollections.observableArrayList();
    private final ObservableList<Proveedor> listaProveedores = FXCollections.observableArrayList();


    @FXML
    public void initialize() {
        tablaProductos.getSelectionModel().selectedItemProperty().addListener((obs, anterior, seleccionado) -> {
            if (seleccionado != null) {
                seleccionarProducto(seleccionado);
            }
        });

        cmbTipo.getItems().addAll("Saneante","Salud","Cuidado Personal");
        colID.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        colCantidad.setCellValueFactory(new PropertyValueFactory<>("stock"));
        tablaProductos.setItems(getProductos());
        colTipo.setCellValueFactory(cellData -> {
            Producto prod = cellData.getValue();
            String tipo="";
            if (prod instanceof Saneante) {
                tipo = "Saneante";
            } else if (prod instanceof Salud) {
                tipo = "Salud";
            } else if (prod instanceof CuidadoPersonal) {
                tipo = "CuidadoPersonal";
            }

            return new SimpleStringProperty(tipo);
        });
        colRutProveedor.setCellValueFactory(new PropertyValueFactory<>("Rut Proveedor"));
        colProveedor.setCellValueFactory(new PropertyValueFactory<>("Nombre Proveedor"));

        cargarProductos();

    }

    private ObservableList<Producto> getProductos() {
        return listaProductos;
    }

    private void cargarProductos() {
        try {
            listaProductos.setAll(DistribuidoraDao.listarTodos());
        } catch (PersistenciaException e) {
            mostrarError("No fue posible cargar los productos. Revisa MySQL y la conexión.", e);
        }
    }

    @FXML
    private void guardarProducto() throws SQLException, PersistenciaException {
        String nombre =  TxtNombre.getText();
        String precioTxt = TxtPrecio.getText();
        String CantidadTxt =TxtCantidad.getText();
        String TipoPiso =TxtTipoPiso.getText();
        String MLProductoTxt = TxtMLProducto.getText();
        String TipoCuidado = TxtTipoCuidado.getText();
        String MLProducto2Txt = TxtMLProducto2.getText();
        String UnidadesTxt = TxtUnidades.getText();
        Boolean Desechable = CHKDesechable.isSelected();
        String rut = TxtRut.getText();
        String NombreP = TxtNombreP.getText();


        int precio= Integer.parseInt(precioTxt);
        int Cantidad= Integer.parseInt(CantidadTxt);
        int MLProducto= Integer.parseInt(MLProductoTxt);
        int MLProducto2= Integer.parseInt(MLProducto2Txt);
        int Unidades= Integer.parseInt(UnidadesTxt);

        if (cmbTipo.getValue().equals("Saneante")) {
            Proveedor P = new Proveedor(rut,NombreP);
            Saneante s1= new Saneante(0,nombre,precio,Cantidad,P,TipoPiso,MLProducto);
            DistribuidoraDao.insertar(s1);
        }
        else if (cmbTipo.getValue().equals("Salud")) {
            Proveedor P = new Proveedor(rut,NombreP);
            Salud s2 = new Salud(0, nombre, precio, Cantidad,P,Unidades,Desechable);
            DistribuidoraDao.insertar(s2);
        }
        else if (cmbTipo.getValue().equals("Cuidado Personal")) {
            Proveedor P = new Proveedor(rut,NombreP);
            CuidadoPersonal c = new CuidadoPersonal(0, nombre, precio, Cantidad,P,MLProducto2,TipoCuidado);
            DistribuidoraDao.insertar(c);
        }
        cargarProductos();
    }

    @FXML
    private void actualizarProducto() throws SQLException, PersistenciaException {
        String nombre =  TxtNombre.getText();
        String precioTxt = TxtPrecio.getText();
        String CantidadTxt =TxtCantidad.getText();
        String TipoPiso =TxtTipoPiso.getText();
        String MLProductoTxt = TxtMLProducto.getText();
        String TipoCuidado = TxtTipoCuidado.getText();
        String MLProducto2Txt = TxtMLProducto2.getText();
        String UnidadesTxt = TxtUnidades.getText();
        CheckBox Desechablechk = CHKDesechable;
        String rut = TxtRut.getText();
        String NombreP = TxtNombreP.getText();

        int precio= Integer.parseInt(precioTxt);
        int Cantidad= Integer.parseInt(CantidadTxt);

        if (cmbTipo.getValue().equals("Saneante")) {
            Proveedor P = new Proveedor(rut,NombreP);
            int MLProducto= Integer.parseInt(MLProductoTxt);
            Saneante s1= new Saneante(0,nombre,precio,Cantidad,P,TipoPiso,MLProducto);
            DistribuidoraDao.actualizar(s1);
        }
        else if (cmbTipo.getValue().equals("Salud")) {
            Proveedor P = new Proveedor(rut,NombreP);
            int Unidades = Integer.parseInt(UnidadesTxt);
            boolean Desechable= Boolean.parseBoolean(String.valueOf(Desechablechk));
            Salud s2= new Salud(0,nombre,precio,Cantidad,P,Unidades,Desechable);
            DistribuidoraDao.actualizar(s2);
        }
        else if (cmbTipo.getValue().equals("Cuidado Personal")) {
            Proveedor P = new Proveedor(rut,NombreP);
            int MLProducto2= Integer.parseInt(MLProducto2Txt);
            CuidadoPersonal c= new CuidadoPersonal(0,nombre,precio,Cantidad,P,MLProducto2,TipoCuidado);
            DistribuidoraDao.actualizar(c);
        }
        cargarProductos();
    }

    @FXML
    private void eliminarProducto() {
        Producto seleccionado = tablaProductos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            Alert alerta = new Alert(Alert.AlertType.INFORMATION);
            alerta.setTitle("Selecciona un Producto");
            alerta.setHeaderText(null);
            alerta.setContentText("Selecciona una fila de la tabla antes de eliminar.");
            alerta.showAndWait();
            return;
        }
        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar eliminación");
        confirmacion.setHeaderText("¿Eliminar a " + seleccionado.getNombre() + "?");
        confirmacion.setContentText("Esta acción quitará el registro de la lista actual.");
        confirmacion.showAndWait().filter(respuesta -> respuesta == javafx.scene.control.ButtonType.OK)
                .ifPresent(respuesta -> {
                    try {
                        DistribuidoraDao.eliminar(seleccionado.getCodigo());
                    } catch (PersistenciaException e) {
                        throw new RuntimeException(e);
                    }
                });
        cargarProductos();
    }

    @FXML
    private void seleccionarProducto(Producto seleccionado) {
        limpiar();
        TxtNombre.setText(seleccionado.getNombre());
        TxtPrecio.setText(Double.toString(seleccionado.getPrecio()));
        TxtCantidad.setText(Integer.toString(seleccionado.getStock()));
        if (seleccionado instanceof Saneante) {
            cmbTipo.setValue("Saneante");
            TxtTipoPiso.setText(((Saneante) seleccionado).getTipo_piso());
            TxtMLProducto.setText(Integer.toString(((Saneante) seleccionado).getMl_producto()));
        }
        else if(seleccionado instanceof Salud) {
            cmbTipo.setValue("Salud");
            TxtUnidades.setText(Integer.toString(((Salud) seleccionado).getUnidadesPorPaquete()));
        }
        else if(seleccionado instanceof CuidadoPersonal){
            cmbTipo.setValue("Cuidado Personal");
            TxtTipoCuidado.setText(((CuidadoPersonal) seleccionado).getTipo());
            TxtMLProducto2.setText(Integer.toString(((CuidadoPersonal) seleccionado).getMl()));
        }

    }

    @FXML
    private void limpiar(){
        TxtNombre.clear();
        TxtPrecio.clear();
        TxtCantidad.clear();
        TxtTipoPiso.clear();
        TxtMLProducto.clear();
        TxtTipoCuidado.clear();
        TxtMLProducto2.clear();
        TxtUnidades.clear();
        TxtRut.clear();
        TxtNombreP.clear();

    }

    private void mostrarError(String mensaje, Exception e) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(mensaje);
        alert.setContentText(e.getMessage());
        alert.showAndWait();
        lblEstado.setText("Se produjo un error. Revisa la conexión.");
        e.printStackTrace();
    }

}
