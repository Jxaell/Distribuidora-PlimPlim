package cl.duoc.distribuidoraplimplim.models;

public abstract class Producto implements Descuento{
    private String codigo;
    private String nombre;
    private int precio;
    private int stock;
    private Proveedor proveedor;

    public Producto() {
    }

    public Producto(String codigo, String nombre, int precio, int stock) {
        this.setCodigo(codigo);
        this.setNombre(nombre);
        this.setPrecio(precio);
        this.setStock(stock);
        this.setProveedor(proveedor);
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (codigo == null || codigo.isEmpty()) {
            throw new  IllegalArgumentException("El codigo es obligatorio");
        }
        else {
            this.codigo = codigo;
        }
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isEmpty())
            throw new  IllegalArgumentException("El nombre es obligatorio");
        this.nombre = nombre;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        if (precio < 0)
            throw new  IllegalArgumentException("El precio es obligatorio");
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        if  (stock < 0)
            throw new  IllegalArgumentException("El stock es obligatorio");
        this.stock = stock;
    }

    public Proveedor getProveedor() {
        return proveedor;
    }
    public void setProveedor(Proveedor proveedor) {
        if (proveedor == null)
            throw new  IllegalArgumentException("El proveedor es obligatorio");
        this.proveedor = proveedor;
    }

    public abstract double calcularPrecioFinal();
    @Override
    public boolean descontar(int cantidad) {
        return false;
    }

    @Override
    public double calculo(int cantidad) {
        if ( cantidad >= 20)
            throw new  IllegalArgumentException("El cantidad es obligatorio");
        return calcularPrecioFinal() * cantidad;
    }
}

