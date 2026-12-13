package cl.duoc.distribuidoraplimplim.models;

public class Salud {
    private int UnidadesPorPaquete;
    private boolean desechable;

    public Salud(int unidadesPorPaquete, boolean desechable) {
        UnidadesPorPaquete = unidadesPorPaquete;
        this.desechable = desechable;
    }

    public int getUnidadesPorPaquete() {
        return UnidadesPorPaquete;
    }

    public void setUnidadesPorPaquete(int unidadesPorPaquete) {
        UnidadesPorPaquete = unidadesPorPaquete;
    }

    public boolean isDesechable() {
        return desechable;
    }

    public void setDesechable(boolean desechable) {
        this.desechable = desechable;
    }
}
