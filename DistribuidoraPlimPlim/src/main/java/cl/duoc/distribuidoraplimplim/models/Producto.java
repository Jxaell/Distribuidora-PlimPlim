package cl.duoc.distribuidoraplimplim.models;

public abstract class Producto implements Descuento {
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

    @Override
    public double CalcularDescuento(int precio) {
        return precio * (0.1);
    }

    @Override
    public double CalcularPrecioFinal(int precio) {
        return precio - CalcularDescuento(precio);
    }
}

