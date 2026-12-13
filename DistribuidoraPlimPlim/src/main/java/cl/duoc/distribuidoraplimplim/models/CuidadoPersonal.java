package cl.duoc.distribuidoraplimplim.models;

public class CuidadoPersonal extends Producto {
    private int ml;
    private String tipo;

    public CuidadoPersonal(int codigo, String nombre, int precio, int stock, int ml, String tipo) {
        super(codigo, nombre, precio, stock);
        this.ml = ml;
        this.tipo = tipo;
    }

    public int getMl() {
        return ml;
    }

    public void setMl(int ml) {
        this.ml = ml;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
}
