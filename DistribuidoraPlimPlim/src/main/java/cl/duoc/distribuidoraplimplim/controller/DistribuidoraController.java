package cl.duoc.distribuidoraplimplim.controller;

import cl.duoc.distribuidoraplimplim.dao.PersistenciaException;
import cl.duoc.distribuidoraplimplim.dao.DistribuidoraDao;
import cl.duoc.distribuidoraplimplim.models.*;


import cl.duoc.distribuidoraplimplim.repository.DistribuidoraRepository;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;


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
    @FXML private Label lblProductoCompra;
    @FXML private Label lblPrecioUnitario;
    @FXML private TextField TxtCantidadCompra;
    @FXML private Label lblSubtotal;
    @FXML private Label lblDescuento;
    @FXML private Label lblPrecioFinal;


    @FXML
    public void initialize() {
        tablaProductos.getSelectionModel().selectedItemProperty().addListener((obs, anterior, seleccionado) -> {
            if (seleccionado != null) {
                seleccionarProducto(seleccionado);
            }
        });

        cmbTipo.getItems().addAll("Saneante","Salud","Cuidado Personal");
        colID.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        colCantidad.setCellValueFactory(new PropertyValueFactory<>("stock"));
        tablaProductos.setItems(DistribuidoraRepository.getProductos());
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
        colRutProveedor.setCellValueFactory(cellData -> {
            Producto prod = cellData.getValue();
            return new SimpleStringProperty(prod.getProveedor().getRut());
        });

        colProveedor.setCellValueFactory(cellData -> {
            Producto prod = cellData.getValue();
            return new SimpleStringProperty(prod.getProveedor().getNombre());
        });
        cargarProductos();

    }


    private void cargarProductos() {
        try {
            DistribuidoraRepository.cargarProductos();
        } catch (PersistenciaException e) {
            mostrarError("No fue posible cargar los productos. Revisa MySQL y la conexión.", e);
        }
    }

    @FXML
    private void guardarProducto() throws PersistenciaException {
        try {

            String nombre = TxtNombre.getText();
            String precioTxt = TxtPrecio.getText();
            String CantidadTxt = TxtCantidad.getText();
            String TipoPiso = TxtTipoPiso.getText();
            String MLProductoTxt = TxtMLProducto.getText();
            String TipoCuidado = TxtTipoCuidado.getText();
            String MLProducto2Txt = TxtMLProducto2.getText();
            String UnidadesTxt = TxtUnidades.getText();
            Boolean Desechable = CHKDesechable.isSelected();
            String rut = TxtRut.getText();
            String NombreP = TxtNombreP.getText();

            Proveedor proveedor = new Proveedor(rut, NombreP);


            int precio = Integer.parseInt(precioTxt);
            int Cantidad = Integer.parseInt(CantidadTxt);


            if (cmbTipo.getValue().equals("Saneante")) {
                int MLProducto = Integer.parseInt(MLProductoTxt);
                Saneante s1 = new Saneante(0, nombre, precio, Cantidad, proveedor, TipoPiso, MLProducto);
                DistribuidoraRepository.guardarProducto(s1);
            } else if (cmbTipo.getValue().equals("Salud")) {
                int Unidades = Integer.parseInt(UnidadesTxt);
                Salud s2 = new Salud(0, nombre, precio, Cantidad, proveedor, Unidades, Desechable);
                DistribuidoraRepository.guardarProducto(s2);
            } else if (cmbTipo.getValue().equals("Cuidado Personal")) {
                int MLProducto2 = Integer.parseInt(MLProducto2Txt);
                CuidadoPersonal c = new CuidadoPersonal(0, nombre, precio, Cantidad,proveedor, MLProducto2, TipoCuidado);
                DistribuidoraRepository.guardarProducto(c);
            }
        } catch (NumberFormatException e) {
            mostrarError("Debes ingresar valores validos.", e);
        } catch (IllegalArgumentException e) {
            mostrarError("Revisa los datos ingresados.", e);
        } catch (PersistenciaException e) {
            mostrarError("No se pudo guardar los productos.", e);
        }
    }

    @FXML
    private void actualizarProducto() throws PersistenciaException {

        Producto seleccionado = tablaProductos.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            Alert alerta = new Alert(Alert.AlertType.INFORMATION);
            alerta.setTitle("Selecciona un Producto");
            alerta.setContentText("Selecciona un producto antes de actualizar.");
            alerta.showAndWait();
            return;
        }

        int codigo = seleccionado.getCodigo();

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

        Proveedor proveedor = new Proveedor(rut, NombreP);

        if (cmbTipo.getValue().equals("Saneante")) {

            int MLProducto= Integer.parseInt(MLProductoTxt);
            Saneante s1= new Saneante(codigo,nombre,precio,Cantidad,proveedor,TipoPiso,MLProducto);
            DistribuidoraRepository.actualizarProducto(s1);
        }
        else if (cmbTipo.getValue().equals("Salud")) {

            int Unidades = Integer.parseInt(UnidadesTxt);
            boolean Desechable= Boolean.parseBoolean(String.valueOf(Desechablechk));
            Salud s2= new Salud(codigo,nombre,precio,Cantidad,proveedor,Unidades,Desechable);
            DistribuidoraRepository.actualizarProducto(s2);
        }
        else if (cmbTipo.getValue().equals("Cuidado Personal")) {

            int MLProducto2= Integer.parseInt(MLProducto2Txt);
            CuidadoPersonal c= new CuidadoPersonal(codigo,nombre,precio,Cantidad,proveedor,MLProducto2,TipoCuidado);
            DistribuidoraRepository.actualizarProducto(c);
        }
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
                        DistribuidoraRepository.eliminarProducto(seleccionado);
                    } catch (PersistenciaException e) {
                        mostrarError("Error al eliminar el producto", e);
                    }
                });
    }

    @FXML
    private void seleccionarProducto(Producto seleccionado) {
        limpiar();
        TxtNombre.setText(seleccionado.getNombre());
        TxtPrecio.setText(Integer.toString(seleccionado.getPrecio()));
        TxtCantidad.setText(Integer.toString(seleccionado.getStock()));
        TxtRut.setText(seleccionado.getProveedor().getRut());
        TxtNombreP.setText(seleccionado.getProveedor().getNombre());
        lblProductoCompra.setText(seleccionado.getNombre());
        lblPrecioUnitario.setText("$" + seleccionado.getPrecio());

        TxtCantidadCompra.clear();
        lblSubtotal.setText("$0");
        lblDescuento.setText("$0");
        lblPrecioFinal.setText("$0");

        if (seleccionado instanceof Saneante) {
            cmbTipo.setValue("Saneante");
            TxtTipoPiso.setText(((Saneante) seleccionado).getTipo_piso());
            TxtMLProducto.setText(Integer.toString(((Saneante) seleccionado).getMl_producto()));
        }
        else if(seleccionado instanceof Salud) {
            cmbTipo.setValue("Salud");
            TxtUnidades.setText(Integer.toString(((Salud) seleccionado).getUnidadesPorPaquete()));
            CHKDesechable.setSelected(((Salud) seleccionado).isDesechable());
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
        CHKDesechable.setSelected(false);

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

    @FXML
    private void calcularCompra() {
        Producto seleccionado = tablaProductos.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            Alert alerta = new Alert(Alert.AlertType.INFORMATION);
            alerta.setTitle("Selecciona un producto");
            alerta.setContentText("Debes seleccionar un producto.");
            alerta.showAndWait();
            return;
        }

        try {
            int cantidad = Integer.parseInt(TxtCantidadCompra.getText());

            if (cantidad <= 0 || cantidad > seleccionado.getStock()) {
                throw new IllegalArgumentException("Cantidad no válida.");
            }

            int subtotal = seleccionado.getPrecio() * cantidad;
            double descuento = 0;
            double precioFinal = subtotal;

            if (cantidad > 20) {
                descuento = seleccionado.CalcularDescuento(subtotal);
                precioFinal = seleccionado.CalcularPrecioFinal(subtotal);
            }

            lblSubtotal.setText("$" + subtotal);
            lblDescuento.setText("$" + descuento);
            lblPrecioFinal.setText("$" + precioFinal);

        } catch (IllegalArgumentException e) {
            mostrarError("Revisa la cantidad ingresada.", e);
        }
    }
}
