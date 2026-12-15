package cl.duoc.distribuidoraplimplim.models;

public class Saneante extends Producto implements Descuento {

    private String tipo_piso;
    private int ml_producto;

    public Saneante(String codigo, String nombre, int precio, int stock, String tipo_piso, int ml_producto) {
        super(codigo, nombre, precio, stock);
        this.setTipo_piso(tipo_piso);
        this.setMl_producto(ml_producto);
    }

    public Saneante() {
    }

    public String getTipo_piso() {
        return tipo_piso;
    }

    public void setTipo_piso(String tipo_piso) {
        if ( tipo_piso == null || tipo_piso.isEmpty() ) {
            throw new IllegalArgumentException("El tipo de piso no puede ser nulo o estar vacio");
        }
        else {
            this.tipo_piso = tipo_piso;
        }

    }

    public int getMl_producto() {
        return ml_producto;
    }

    public void setMl_producto(int ml_producto) {
        if (  ml_producto < 0 || ml_producto > 5000 ) {
            throw new IllegalArgumentException("Los ml deben ser desde 0 a 5000 ");
        }
        else {
            this.ml_producto = ml_producto;
        }
    }

    @Override
    public double calcularPrecioFinal() {
        return 0;
    }
}
