package cl.duoc.distribuidoraplimplim.models;

public interface Descuento {
    boolean descontar(int cantidad);
    double calculo(int cantidad);
}
