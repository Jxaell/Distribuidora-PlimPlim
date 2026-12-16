package cl.duoc.distribuidoraplimplim.models;

public class Salud extends Producto implements Descuento {
    private int unidadesPorPaquete;
    private boolean desechable;

    public Salud(int codigo, String nombre, int precio, int stock, Proveedor proveedor, int unidadesPorPaquete, boolean desechable) {
        super(codigo, nombre, precio, stock, proveedor);
        this.setUnidadesPorPaquete(unidadesPorPaquete);
        this.setDesechable(desechable);
    }

    public int getUnidadesPorPaquete() {
        return unidadesPorPaquete;
    }

    public void setUnidadesPorPaquete(int unidadesPorPaquete) {
        if ( unidadesPorPaquete < 1 || unidadesPorPaquete > 100) {
            throw new IllegalArgumentException("Las unidades por paquete deben ser entre 1 y 100");
        }
        else {
            this.unidadesPorPaquete = unidadesPorPaquete;
        }
    }

    public boolean isDesechable() {
        return desechable;
    }

    public void setDesechable(boolean desechable) {
        this.desechable = desechable;
    }

    @Override
    public double CalcularDescuento(int precio) {
        return precio * (0.1);
    }

    @Override
    public double CalcularPrecioFinal(int precio) {
        return precio - CalcularDescuento(precio);
    }
}

