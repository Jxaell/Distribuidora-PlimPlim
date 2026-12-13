package cl.duoc.distribuidoraplimplim.models;

public class CuidadoPersonal extends producto{
    private int ML;
    private String tipo;

    public CuidadoPersonal(int codigo, String nombre, int precio, int stock, int ML, String tipo) {
        super(codigo, nombre, precio, stock);
        this.ML = ML;
        this.tipo = tipo;
    }

    public int getML() {
        return ML;
    }

    public void setML(int ML) {
        this.ML = ML;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
}
