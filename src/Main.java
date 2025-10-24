import model.Deposito;
import model.Orden;
import model.Producto;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        Deposito deposito = new Deposito();

        // Productos iniciales.
        deposito.agregarProducto(new Producto("Monitor Full HD 24''", 199.99, 15));
        deposito.agregarProducto(new Producto("Disco SSD 1TB", 115.50, 22));
        deposito.agregarProducto(new Producto("Router WiFi 6", 189.00, 10));
        deposito.agregarProducto(new Producto("Tarjeta Gráfica GTX", 750.00, 5));
        deposito.agregarProducto(new Producto("Audífonos Noise Cancelling", 279.95, 18));
        deposito.agregarProducto(new Producto("Teclado Mecánico RGB", 125.40, 30));

        int opcionUsuario;

        System.out.println("=============================================");
        System.out.println("🛒 ¡Bienvenido a la App de Compras!");
        System.out.println("=============================================");

        while (true) {
            System.out.println("""
                    =============================================
                    📋 MENÚ PRINCIPAL
                    ---------------------------------------------
                    Ingrese el número equivalente a la opción:
                    ---------------------------------------------
                    0️⃣  - Finalizar programa
                    1️⃣  - Crear un producto
                    2️⃣  - Listar productos
                    3️⃣  - Buscar por nombre
                    4️⃣  - Editar nombre de producto
                    5️⃣  - Borrar producto
                    6️⃣  - Crear una orden de compra
                    =============================================
                    """);

            try {
                opcionUsuario = Integer.parseInt(entrada.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("⚠️ Ingrese un número válido");
                continue;
            }

            switch (opcionUsuario) {
                case 0 -> {
                    System.out.println("👋 ¡Hasta luego! Gracias por usar la app 🛒");
                    return;
                }
                case 1 -> crearProducto(deposito, entrada);
                case 2 -> deposito.listarProductos();
                case 3 -> buscarProductoPorNombre(deposito, entrada);
                case 4 -> editarProducto(deposito, entrada);
                case 5 -> borrarProducto(deposito, entrada);
                case 6 -> crearOrden(deposito, entrada);
                default -> System.out.println("❌ Opción inválida.");
            }
        }
    }

    public static void crearOrden(Deposito deposito, Scanner entrada) {
        Orden nuevaOrden = new Orden();
        int opcionUsuario;

        System.out.println("=============================================");
        System.out.println("🧾 Vamos a crear su orden de compra");
        System.out.println("=============================================");

        while (true) {
            System.out.println("""
                    ---------------------------------------------
                    🧭 MENÚ DE ORDEN
                    ---------------------------------------------
                    0️⃣  - Volver al menú principal
                    1️⃣  - Listar productos disponibles
                    2️⃣  - Agregar producto a la orden
                    3️⃣  - Eliminar producto de la orden
                    4️⃣  - Mostrar orden actual
                    5️⃣  - Confirmar orden
                    =============================================
                    """);

            try {
                opcionUsuario = Integer.parseInt(entrada.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("⚠️ Ingrese un número válido");
                continue;
            }

            switch (opcionUsuario) {
                case 0 -> {
                    return;
                }
                case 1 -> deposito.listarProductos();
                case 2 -> {
                    System.out.println("Ingrese el ID del producto:");
                    int idAgregar = Integer.parseInt(entrada.nextLine().trim());
                    Producto productoAgregar = deposito.buscarPorId(idAgregar);
                    System.out.println("Ingrese la cantidad:");
                    int cantidadAgregar = Integer.parseInt(entrada.nextLine().trim());
                    nuevaOrden.agregarProducto(productoAgregar, cantidadAgregar);
                }
                case 3 -> {
                    System.out.println("Ingrese el ID del producto:");
                    int idQuitar = Integer.parseInt(entrada.nextLine().trim());
                    Producto productoQuitar = deposito.buscarPorId(idQuitar);
                    System.out.println("Ingrese la cantidad a quitar:");
                    int cantidadQuitar = Integer.parseInt(entrada.nextLine().trim());
                    nuevaOrden.removerProducto(productoQuitar, cantidadQuitar);
                }
                case 4 -> nuevaOrden.mostrarProductos();
                case 5 -> {
                    nuevaOrden.confirmarOrden();
                    return;
                }
                default -> System.out.println("❌ Opción inválida.");
            }
        }
    }

    public static void crearProducto(Deposito deposito, Scanner entrada) {
        try {
            System.out.println("🧩 Creando nuevo producto...");
            System.out.println("---------------------------------------------");

            System.out.print("📛 Nombre: ");
            String nombre = entrada.nextLine().trim();
            System.out.println("---------------------------------------------");

            System.out.print("💲 Precio: ");
            double precio = Double.parseDouble(entrada.nextLine().trim());
            System.out.println("---------------------------------------------");

            System.out.print("📦 Stock: ");
            int stock = Integer.parseInt(entrada.nextLine().trim());
            System.out.println("---------------------------------------------");

            deposito.agregarProducto(new Producto(nombre, precio, stock));

            System.out.println("✅ Producto agregado correctamente");
            System.out.println("---------------------------------------------");
        } catch (NumberFormatException e) {
            System.out.println("⚠️ Datos inválidos. Intente nuevamente.");
        }

        pausa();
    }

    public static void buscarProductoPorNombre(Deposito deposito, Scanner entrada) {
        System.out.println("🔎 Ingrese el nombre a buscar:");
        String nombre = entrada.nextLine();
        System.out.println("---------------------------------------------");

        deposito.buscarPorNombre(nombre).forEach(System.out::println);
        System.out.println("---------------------------------------------");

        pausa();
    }

    public static void editarProducto(Deposito deposito, Scanner entrada) {
        System.out.println("✏️ Ingrese el ID del producto a editar:");
        int id = Integer.parseInt(entrada.nextLine().trim());
        System.out.println("---------------------------------------------");

        Producto producto = deposito.buscarPorId(id);
        if (producto == null) {
            System.out.println("❌ No se encontró el producto");
            System.out.println("---------------------------------------------");
            return;
        }

        System.out.println("Producto actual: " + producto);
        System.out.println("---------------------------------------------");
        System.out.println("Nuevo nombre:");
        String nuevoNombre = entrada.nextLine();
        producto.setNombre(nuevoNombre);
        System.out.println("✅ Producto actualizado correctamente");
        System.out.println("---------------------------------------------");

        pausa();
    }

    public static void borrarProducto(Deposito deposito, Scanner entrada) {
        System.out.println("🗑️ Ingrese el ID del producto a eliminar:");
        int id = Integer.parseInt(entrada.nextLine().trim());
        System.out.println("---------------------------------------------");

        Producto producto = deposito.buscarPorId(id);

        if (producto == null) {
            System.out.println("❌ No se encontró el producto");
            System.out.println("---------------------------------------------");
            return;
        }

        System.out.println("¿Confirmar eliminación de " + producto.getNombre() + "? (s/n)");
        String confirm = entrada.nextLine();

        if (confirm.equalsIgnoreCase("s")) {
            deposito.eliminarProducto(id);
            System.out.println("✅ Producto eliminado correctamente");
        } else {
            System.out.println("❎ Operación cancelada");
        }

        System.out.println("---------------------------------------------");
        pausa();
    }

    public static void pausa() {
        Scanner entrada = new Scanner(System.in);
        System.out.println("⏸️ Pulse ENTER para continuar...");
        entrada.nextLine();
        System.out.println("\n\n\n");
    }
}
