package cl.duoc.distribuidoraplimplim.models;

public class Proveedor {
    private String rut;
    private String nombre;

    public Proveedor(String rut, String nombre) {
        this.setRut(rut);
        this.setNombre(nombre);
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        if ( rut == null) {
            throw new IllegalArgumentException("El rut no puede ser nulo");

        }
        else if (rut.length() >= 11 && rut.length() <= 12 ) {
            this.rut =rut;
        }
        else {
            throw new IllegalArgumentException("El rut debe contener entre 11 y 12 caracteres");
        }
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (  nombre == null ) {
            throw new IllegalArgumentException("El nombre no puede ser nulo");
        }
        this.nombre = nombre;
    }

}
