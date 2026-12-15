package cl.duoc.distribuidoraplimplim.models;

public class Producto {
    private int codigo;
    private String nombre;
    private int precio;
    private int stock;
    private String estado = "Solicitado";
    private Proveedor proveedor;

    public Producto() {
    }

    public Producto(int codigo, String nombre, int precio, int stock) {
        this.setCodigo(codigo);
        this.setNombre(nombre);
        this.setPrecio(precio);
        this.setStock(stock);
        this.setProveedor(proveedor);
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getEstado() {
        return estado;
    }
    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Proveedor getProveedor() {
        return proveedor;
    }
    public void setProveedor(Proveedor proveedor) {
        this.proveedor = proveedor;
    }
}

