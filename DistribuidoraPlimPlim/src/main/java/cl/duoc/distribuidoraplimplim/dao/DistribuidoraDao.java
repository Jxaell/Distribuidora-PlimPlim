package cl.duoc.distribuidoraplimplim.dao;

import cl.duoc.distribuidoraplimplim.database.ConexionDatabase;
import cl.duoc.distribuidoraplimplim.models.Salud;
import cl.duoc.distribuidoraplimplim.models.Producto;
import cl.duoc.distribuidoraplimplim.models.Saneante;
import cl.duoc.distribuidoraplimplim.models.CuidadoPersonal;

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
                if (tipo == 1) {
                    listaProductos.add(new Saneante(
                            rs.getInt("ID"),
                            rs.getString("Nombre"),
                            rs.getInt("Precio"),
                            rs.getInt("Cantidad"),
                            rs.getString("Tipo Piso"),
                            rs.getInt("Ml Producto")
                            ));
                } else if (tipo == 2) {
                    listaProductos.add(new Salud(
                            rs.getInt("ID"),
                            rs.getString("Nombre"),
                            rs.getInt("Precio"),
                            rs.getInt("Cantidad"),
                            rs.getInt("Unidades por paquete"),
                            rs.getBoolean("Es desechable")
                    ));
                }
                else if (tipo == 3) {
                    listaProductos.add(new CuidadoPersonal(
                            rs.getInt("ID"),
                            rs.getString("Nombre"),
                            rs.getInt("Precio"),
                            rs.getInt("Cantidad"),
                            rs.getInt("Ml Producto"),
                            rs.getString("Tipo Cuidado")
                    ));
                }
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al listar los productos desde la base de datos", e);
        }
        return listaProductos;
    }

    public static void insertar(Producto producto) throws SQLException {
        if (producto instanceof Saneante) {
            Saneante san=(Saneante) producto;
            String sql = "INSERT INTO producto(nombre, precio, stock,tipo_piso,ml_producto) VALUES (?,?,?,?,?)";
            Connection con = ConexionDatabase.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, san.getNombre());
            ps.setDouble(2, san.getPrecio());
            ps.setInt(3, san.getStock());
            ps.setString(4, san.getTipo_piso());
            ps.setInt(5, san.getMl_producto());
            ps.executeUpdate();
        }
        else if (producto instanceof Salud ){
            Salud sal=(Salud) producto;
            String sql = "INSERT INTO producto(nombre, precio, stock,talla,material,id_tipo) VALUES (?,?,?,?,?,?)";
            Connection con = ConexionDatabase.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, sal.getNombre());
            ps.setDouble(2, sal.getPrecio());
            ps.setInt(3, sal.getStock());
            ps.setInt(4, sal.getUnidadesPorPaquete());
            ps.setBoolean(5, sal.isDesechable());
            ps.executeUpdate();
        }
        else if (producto instanceof CuidadoPersonal){
            CuidadoPersonal cuid=(CuidadoPersonal) producto;
            String sql = "UPDATE producto SET nombre=?, precio=?, stock=?,garantia=null,talla=?,material=?,id_tipo=2 WHERE id=?";
            Connection con = ConexionDatabase.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, cuid.getNombre());
            ps.setInt(2, cuid.getPrecio());
            ps.setInt(3, cuid.getStock());
            ps.setString(4, cuid.getTipo());
            ps.setInt(5, cuid.getMl());

            ps.executeUpdate();
        }
    }

    public static void actualizar(Producto producto) throws SQLException {
        if (producto instanceof Saneante) {
            Saneante san=(Saneante) producto;
            String sql = "INSERT INTO producto(nombre, precio, stock,tipo_piso,ml_producto) VALUES (?,?,?,?,?)";
            Connection con = ConexionDatabase.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, san.getNombre());
            ps.setDouble(2, san.getPrecio());
            ps.setInt(3, san.getStock());
            ps.setString(4, san.getTipo_piso());
            ps.setInt(5, san.getMl_producto());
            ps.executeUpdate();
        }
        else if (producto instanceof Salud ){
            Salud sal=(Salud) producto;
            String sql = "INSERT INTO producto(nombre, precio, stock,talla,material,id_tipo) VALUES (?,?,?,?,?,?)";
            Connection con = ConexionDatabase.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, sal.getNombre());
            ps.setDouble(2, sal.getPrecio());
            ps.setInt(3, sal.getStock());
            ps.setInt(4, sal.getUnidadesPorPaquete());
            ps.setBoolean(5, sal.isDesechable());
            ps.executeUpdate();
        }
        else if (producto instanceof CuidadoPersonal){
            CuidadoPersonal cuid=(CuidadoPersonal) producto;
            String sql = "UPDATE producto SET nombre=?, precio=?, stock=?,garantia=null,talla=?,material=?,id_tipo=2 WHERE id=?";
            Connection con = ConexionDatabase.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, cuid.getNombre());
            ps.setInt(2, cuid.getPrecio());
            ps.setInt(3, cuid.getStock());
            ps.setString(4, cuid.getTipo());
            ps.setInt(5, cuid.getMl());

            ps.executeUpdate();
        }
    }

    public static void eliminar(int idd) throws SQLException {
        String sql = "DELETE FROM producto WHERE id=?";
        Connection con = ConexionDatabase.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, idd);
        ps.executeUpdate();
    }
}
