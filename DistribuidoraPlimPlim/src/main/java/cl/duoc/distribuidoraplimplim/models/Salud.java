package cl.duoc.distribuidoraplimplim.models;

public class Salud extends Producto {
    private int unidadesPorPaquete;
    private boolean desechable;

    public Salud(int codigo, String nombre, int precio, int stock, int unidadesPorPaquete, boolean desechable) {
        super(codigo, nombre, precio, stock);
        this.unidadesPorPaquete = unidadesPorPaquete;
        this.desechable = desechable;
    }

    public int getUnidadesPorPaquete() {
        return unidadesPorPaquete;
    }

    public void setUnidadesPorPaquete(int unidadesPorPaquete) {
        this.unidadesPorPaquete = unidadesPorPaquete;
    }

    public boolean isDesechable() {
        return desechable;
    }

    public void setDesechable(boolean desechable) {
        this.desechable = desechable;
    }
}

