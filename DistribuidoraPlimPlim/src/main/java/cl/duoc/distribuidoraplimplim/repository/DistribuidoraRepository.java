package cl.duoc.distribuidoraplimplim.repository;


import cl.duoc.distribuidoraplimplim.dao.DistribuidoraDao;
import cl.duoc.distribuidoraplimplim.dao.PersistenciaException;
import cl.duoc.distribuidoraplimplim.models.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class DistribuidoraRepository {

    private static final ObservableList<Producto> productos = FXCollections.observableArrayList();

    private DistribuidoraRepository () {
    }
    public static ObservableList<Producto> getProductos() {
        return productos;
    }
    public static void cargarProductos() throws PersistenciaException {
        productos.setAll(DistribuidoraDao.listarTodos());
    }
    public static void guardarProducto(Producto producto) throws  PersistenciaException {
        DistribuidoraDao.insertar(producto);
        cargarProductos();
    }
    public static void actualizarProducto(Producto producto) throws PersistenciaException {
        DistribuidoraDao.actualizar(producto);
        cargarProductos();
    }
    public static void eliminarProducto(Producto producto) throws PersistenciaException {
        DistribuidoraDao.eliminar(producto.getCodigo());
        cargarProductos();

    }

}
