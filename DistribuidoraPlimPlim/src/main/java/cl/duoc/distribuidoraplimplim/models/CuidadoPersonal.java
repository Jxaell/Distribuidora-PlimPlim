package cl.duoc.distribuidoraplimplim.models;

public class CuidadoPersonal extends Producto implements Descuento {
    private int ml;
    private String tipo;

    public CuidadoPersonal(String codigo, String nombre, int precio, int stock, int ml, String tipo) {
        super(codigo, nombre, precio, stock);
        this.setMl(ml);
        this.setTipo(tipo);
    }

    public int getMl() {
        return ml;
    }

    public void setMl(int ml) {
        if (ml < 0 || ml > 5000){
            throw new IllegalArgumentException("Los ml deben ser desde 0 a 5000");
        }
        else {
            this.ml = ml;
        }
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        if (tipo == null || tipo.isEmpty()) {
            throw new IllegalArgumentException("El tipo de Producto a ingresar no puede estar vacio");
        }
        else {
            this.tipo = tipo;
        }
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
