package model;

public class OrdenItem {

    private Producto producto;
    private int cantidad;

    // Constructores
    public OrdenItem(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
    }

    @Override
    public String toString() {
        return String.format("ID: %d, Nombre: %s, Precio: %.2f Cantidad: %d",
                producto.getId(), producto.getNombre(), producto.getPrecio(), cantidad);
    }

    // Getters y Setters
    public int getCantidad() {
        return cantidad;
    }
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public Producto getProduct() {
        return producto;
    }

    public void setProduct(Producto producto) {
        this.producto = producto;
    }
}
