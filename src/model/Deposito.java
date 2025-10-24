package model;

import java.util.ArrayList;

public class Deposito {

    private ArrayList<Producto> listaProductos = new ArrayList<>();

    // Métodos generales
    public void agregarProducto(Producto producto) {
        listaProductos.add(producto);
    }

    public boolean eliminarProducto(int id) {
        return listaProductos.removeIf(p -> p.getId() == id);
    }

    public Producto buscarPorId(int id) {
        for (Producto p : listaProductos) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    public ArrayList<Producto> buscarPorNombre(String nombre) {
        ArrayList<Producto> encontrados = new ArrayList<>();
        for (Producto p : listaProductos) {
            if (p.getNombre().toLowerCase().contains(nombre.toLowerCase())) {
                encontrados.add(p);
            }
        }

        if (encontrados.isEmpty()) {
            System.out.println("❌ No se encontraron productos con ese nombre");
        }
        return encontrados;
    }

    public void listarProductos() {
        if (listaProductos.isEmpty()) {
            System.out.println("⚠️ No hay productos para mostrar");
        } else {
            System.out.println("=======================================");
            System.out.println("📦 LISTA DE PRODUCTOS");
            System.out.println("=======================================");
            listaProductos.forEach(System.out::println);
            System.out.println("=======================================");
        }
    }

    // Getter
    public ArrayList<Producto> getListaProductos() {
        return listaProductos;
    }
}
