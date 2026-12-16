package cl.duoc.distribuidoraplimplim.repository;

import cl.duoc.distribuidoraplimplim.dao.DistribuidoraDao;
import cl.duoc.distribuidoraplimplim.models.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class DistribuidoraRepository {
    private static final DistribuidoraDao dao = new DistribuidoraDao();
    private static final ObservableList<Producto>  productos = FXCollections.observableArrayList();

    private DistribuidoraRepository () {
    }
    public static ObservableList<Producto> getProductos() {
        return productos;
    }
    public static void guardarProducto(Producto producto) {
        productos.add(producto);
    }
    public static void actualizarProducto(Producto producto) {
        productos.set(productos.indexOf(producto), producto);
    }
    public static void eliminarProducto(Producto producto) {
        productos.remove(producto);
    }

}
