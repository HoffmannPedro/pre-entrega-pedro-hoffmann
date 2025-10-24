package model;

public class Producto {
    private static int nextId = 0;
    private int id;
    private String nombre;
    private double precio;
    private int stock;

    // Constructores
    public Producto() {
        this.id = nextId++;
    }
    public Producto(String nombre, double precio, int stock){
        this.id = nextId++;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    public boolean tieneStock(int cantidad) {
        return stock >= cantidad;
    }

    @Override
    public String toString() {
        return String.format("ID: %d, Nombre: %s, Precio: %.2f, Stock: %d", id, nombre, precio, stock);
    }

    // Getters y Setters
    public int getId() {
        return this.id;
    }

    public String getNombre() {
        return this.nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }
    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }
    public void setStock(int stock) {
        this.stock = stock;
    }
}
