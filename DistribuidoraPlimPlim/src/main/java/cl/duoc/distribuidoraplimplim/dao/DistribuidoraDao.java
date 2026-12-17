package cl.duoc.distribuidoraplimplim.dao;

import cl.duoc.distribuidoraplimplim.database.ConexionDatabase;
import cl.duoc.distribuidoraplimplim.models.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class DistribuidoraDao{
    public static List<Producto> listarTodos() throws PersistenciaException {
        List<Producto> listaProductos = new ArrayList<>();

        String sql = "SELECT * FROM producto ORDER BY id";
        try (Connection con = ConexionDatabase.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            int tipo;
            while (rs.next()) {
                tipo = rs.getInt("id_tipo");
              String sqlProveedor = "SELECT * FROM proveedor WHERE rut=?";
                Proveedor proveedor;
                try (PreparedStatement pst = con.prepareStatement(sqlProveedor)) {
                    pst.setString(1, rs.getString("rut_proveedor"));
                    try (ResultSet rst = pst.executeQuery()) {
                         if (rst.next()) {
                             proveedor = new Proveedor(
                                     rst.getString("rut"),
                                     rst.getString("nombre")
                             );
                         } else {
                             throw new PersistenciaException("No se encontro el proveedor");
                         }
                    }
                }
                if (tipo == 1) {
                    listaProductos.add(new Saneante(
                            rs.getInt("id"),
                            rs.getString("nombre"),
                            rs.getInt("precio"),
                            rs.getInt("cantidad"),
                            proveedor,
                            rs.getString("tipo_piso"),
                            rs.getInt("ml_producto")
                            ));
                } else if (tipo == 2) {
                    listaProductos.add(new Salud(
                            rs.getInt("id"),
                            rs.getString("nombre"),
                            rs.getInt("precio"),
                            rs.getInt("cantidad"),
                            proveedor,
                            rs.getInt("unidades_por_paquete"),
                            rs.getBoolean("desechable")
                    ));
                }
                else if (tipo == 3) {
                    listaProductos.add(new CuidadoPersonal(
                            rs.getInt("id"),
                            rs.getString("nombre"),
                            rs.getInt("precio"),
                            rs.getInt("cantidad"),
                            proveedor,
                            rs.getInt("ml"),
                            rs.getString("tipo_cuidado")
                    ));
                }
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al listar los productos desde la base de datos", e);
        }
        return listaProductos;
    }

    public static void guardarProveedor(Proveedor proveedor) throws PersistenciaException {
        String sql = "SELECT * FROM proveedor WHERE rut=?";

        try (Connection con = ConexionDatabase.getConnection(); PreparedStatement ps = con.prepareStatement(sql)){

            ps.setString(1, proveedor.getRut());
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    String sqlInsert = "INSERT INTO proveedor(rut, nombre) VALUES (?, ?)";
                    try (PreparedStatement pst = con.prepareStatement(sqlInsert)) {
                         pst.setString(1, proveedor.getRut());
                         pst.setString(2, proveedor.getNombre());
                         pst.executeUpdate();
                    }
                }
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al guardar proveedor", e);
        }
    }

    public static void insertar(Producto producto) throws PersistenciaException {
        guardarProveedor(producto.getProveedor());
        //Falta agregar los set de proveedor//
        try {
            if (producto instanceof Saneante) {
                Saneante san = (Saneante) producto;
                String sql = "INSERT INTO producto(nombre, precio, cantidad, tipo_piso,ml_producto, id_tipo, rut_proveedor) VALUES (?,?,?,?,?,?,?)";
                Connection con = ConexionDatabase.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, san.getNombre());
                ps.setDouble(2, san.getPrecio());
                ps.setInt(3, san.getStock());
                ps.setString(4, san.getTipo_piso());
                ps.setInt(5, san.getMl_producto());
                ps.setInt(6, 1);
                ps.setString(7, san.getProveedor().getRut());
                ps.executeUpdate();
            } else if (producto instanceof Salud) {
                Salud sal = (Salud) producto;
                String sql = "INSERT INTO producto(nombre, precio, cantidad, unidades_por_paquete, desechable, id_tipo, rut_proveedor) VALUES (?,?,?,?,?,?,?)";
                Connection con = ConexionDatabase.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, sal.getNombre());
                ps.setDouble(2, sal.getPrecio());
                ps.setInt(3, sal.getStock());
                ps.setInt(4, sal.getUnidadesPorPaquete());
                ps.setBoolean(5, sal.isDesechable());
                ps.setInt(6, 2);
                ps.setString(7, sal.getProveedor().getRut());
                ps.executeUpdate();
            } else if (producto instanceof CuidadoPersonal) {
                CuidadoPersonal cuid = (CuidadoPersonal) producto;
                String sql = "INSERT INTO producto(nombre, precio, cantidad, ml, tipo_cuidado, id_tipo, rut_proveedor) VALUES (?,?,?,?,?,?,?)";
                Connection con = ConexionDatabase.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, cuid.getNombre());
                ps.setInt(2, cuid.getPrecio());
                ps.setInt(3, cuid.getStock());
                ps.setInt(4, cuid.getMl());
                ps.setString(5, cuid.getTipo());
                ps.setInt(6, 3);
                ps.setString(7, cuid.getProveedor().getRut());
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al insertar productos", e);
        }
    }

    public static void actualizar(Producto producto) throws PersistenciaException {
        guardarProveedor(producto.getProveedor());
        try {
            if (producto instanceof Saneante) {
                Saneante san = (Saneante) producto;
                String sql = "UPDATE producto SET nombre=?, precio=?, cantidad=?,tipo_piso=?,ml_producto=?,id_tipo=?, rut_proveedor=? WHERE id=?";
                Connection con = ConexionDatabase.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, san.getNombre());
                ps.setDouble(2, san.getPrecio());
                ps.setInt(3, san.getStock());
                ps.setString(4, san.getTipo_piso());
                ps.setInt(5, san.getMl_producto());
                ps.setInt(6, 1);
                ps.setString(7, san.getProveedor().getRut());
                ps.setInt(8, san.getCodigo());
                ps.executeUpdate();
            } else if (producto instanceof Salud) {
                Salud sal = (Salud) producto;
                String sql = "UPDATE producto SET nombre=?, precio=?, cantidad=?,unidades_por_paquete=?,desechable=?,id_tipo=?, rut_proveedor=? WHERE id=?";
                Connection con = ConexionDatabase.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, sal.getNombre());
                ps.setDouble(2, sal.getPrecio());
                ps.setInt(3, sal.getStock());
                ps.setInt(4, sal.getUnidadesPorPaquete());
                ps.setBoolean(5, sal.isDesechable());
                ps.setInt(6, 2);
                ps.setString(7, sal.getProveedor().getRut());
                ps.setInt(8, sal.getCodigo());
                ps.executeUpdate();
            } else if (producto instanceof CuidadoPersonal) {
                CuidadoPersonal cuid = (CuidadoPersonal) producto;
                String sql = "UPDATE producto SET nombre=?, precio=?, cantidad=?,ml=?,tipo_cuidado=?,id_tipo=?, rut_proveedor=? WHERE id=?";
                Connection con = ConexionDatabase.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, cuid.getNombre());
                ps.setInt(2, cuid.getPrecio());
                ps.setInt(3, cuid.getStock());
                ps.setInt(4, cuid.getMl());
                ps.setString(5, cuid.getTipo());
                ps.setInt(6, 3);
                ps.setString(7, cuid.getProveedor().getRut());
                ps.setInt(8, cuid.getCodigo());
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al actualizar productos", e);
        }
    }

    public static void eliminar(int idd) throws PersistenciaException {
        String sql = "DELETE FROM producto WHERE id=?";

        try (Connection con = ConexionDatabase.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idd);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al eliminar producto", e);
        }
    }
}
