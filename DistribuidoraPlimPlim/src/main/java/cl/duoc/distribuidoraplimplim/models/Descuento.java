package cl.duoc.distribuidoraplimplim.models;

public interface Descuento {
    double CalcularDescuento(int precio);

    double CalcularPrecioFinal(int precio);

}