package model;

import java.util.ArrayList;

public class Orden {
    private static int nextInt = 1;

    private int id;
    private ArrayList<OrdenItem> ordenItems;

    // Constructor
    public Orden() {
        this.id = nextInt++;
        this.ordenItems = new ArrayList<>();
    }

    // Métodos generales
    public void agregarProducto(Producto producto, int cantidad) {
        try {
            if (producto == null) throw new IllegalArgumentException("Producto no encontrado");
            if (cantidad <= 0) throw new IllegalArgumentException("La cantidad debe ser mayor que 0");
            if (!producto.tieneStock(cantidad))
                throw new IllegalStateException("Stock insuficiente (" + producto.getStock() + " disponible)");

            OrdenItem existente = ordenItems.stream()
                    .filter(item -> item.getProduct().equals(producto))
                    .findFirst()
                    .orElse(null);

            if (existente != null) {
                existente.setCantidad(existente.getCantidad() + cantidad);
            } else {
                ordenItems.add(new OrdenItem(producto, cantidad));
            }

            producto.setStock(producto.getStock() - cantidad);
            System.out.println("✅ Producto agregado a la orden correctamente");
        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    public void removerProducto(Producto producto, int cantidad) {
        try {
            if (producto == null) throw new IllegalArgumentException("Producto no encontrado");

            OrdenItem existente = ordenItems.stream()
                    .filter(item -> item.getProduct().equals(producto))
                    .findFirst()
                    .orElse(null);

            if (existente == null) throw new IllegalStateException("Ese producto no está en la orden");
            if (cantidad <= 0) throw new IllegalArgumentException("La cantidad debe ser mayor que 0");

            if (cantidad >= existente.getCantidad()) {
                ordenItems.remove(existente);
            } else {
                existente.setCantidad(existente.getCantidad() - cantidad);
            }

            producto.setStock(producto.getStock() + cantidad);
            System.out.println("🗑️ Producto removido de la orden correctamente");
        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    public void mostrarProductos() {
        System.out.println("=======================================");
        System.out.println("🧾 ORDEN DE COMPRA #" + id);
        System.out.println("=======================================");
        if (ordenItems.isEmpty()) {
            System.out.println("⚠️ No hay productos en la orden");
        } else {
            ordenItems.forEach(System.out::println);
        }
        System.out.println("=======================================");
    }

    public double calcularTotal() {
        double total = 0;
        for (OrdenItem i : ordenItems) {
            total += i.getProduct().getPrecio() * i.getCantidad();
        }
        return total;
    }

    public void confirmarOrden() {
        mostrarProductos();
        System.out.println("💰 TOTAL: $" + calcularTotal());
        System.out.println("---------------------------------------------");
        System.out.println("✅ Orden confirmada con éxito");
    }

    // Getter
    public ArrayList<OrdenItem> getOrdenItems() {
        return ordenItems;
    }
}
