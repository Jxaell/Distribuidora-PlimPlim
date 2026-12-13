package cl.duoc.distribuidoraplimplim.models;

public class saneante extends Producto {

    private String tipo_piso;
    private int ml_producto;

    public saneante(int codigo, String nombre, int precio, int stock, String tipo_piso, int ml_producto) {
        super(codigo, nombre, precio, stock);
        this.tipo_piso = tipo_piso;
        this.ml_producto = ml_producto;
    }

    public saneante() {
    }

    public String getTipo_piso() {
        return tipo_piso;
    }

    public void setTipo_piso(String tipo_piso) {
        this.tipo_piso = tipo_piso;
    }

    public int getMl_producto() {
        return ml_producto;
    }

    public void setMl_producto(int ml_producto) {
        this.ml_producto = ml_producto;
    }


}
