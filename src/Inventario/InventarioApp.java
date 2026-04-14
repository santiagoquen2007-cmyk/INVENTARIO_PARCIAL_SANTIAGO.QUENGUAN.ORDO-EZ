package Inventario;
import java.util.ArrayList;
import java.util.Scanner;

public class InventarioApp {

    private Administrador administrador;
    private ArrayList<Producto> productos;
    private ArrayList<Movimiento> movimientos;
    private Scanner scanner;

    public InventarioApp() {
    administrador = new Administrador("Santiago Quenguan Ordoñez");

    productos = new ArrayList<>();
    productos.add(new Producto("Pesas 20kg", 10));
    productos.add(new Producto("Bandas Elasticas", 20));
    productos.add(new Producto("Guantes de Box", 50));
    productos.add(new Producto("Cuerda para Saltar", 30));

    movimientos = new ArrayList<>();
    scanner = new Scanner(System.in);
}

    public void Start() {
        System.out.println("""
                
                """);
        System.out.println("Welcome, " + administrador.getNombre());
        int opcion = -1;
        while (opcion != 0) {
            mostrarMenu();
            opcion = Integer.parseInt(scanner.nextLine());
            switch (opcion) {
                case 1: registrarEntrada(); 
                
                     break;

                case 2: registrarSalida();
                
                     break;
                case 3: verInventario();   
                
                     break;
               
                case 4: verHistorial();   
                
                     break;

                case 0:
                     System.out.println("Gracias por usar el sistema de inventario. ATT: Santiago Quenguan Ordoñez"); 
                     break;

                default: 
                System.out.println("Opción no válida.");
            }
        }
    }

    private void mostrarMenu() {
        System.out.println("\n--- SISTEMA DE INVENTARIO ---");
        System.out.println("1. Registrar Entrada de Producto");
        System.out.println("2. Registrar Salida de Producto");
        System.out.println("3. Ver Estado del Inventario");
        System.out.println("4. Ver Historial de Movimientos");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opción: ");
    }

    public void registrarEntrada() {
        Producto p = seleccionarProducto();
        if (p == null) return;
        System.out.print("Cantidad a ingresar del producto: ");
        int cantidad = Integer.parseInt(scanner.nextLine());

        System.out.print("Fecha (dd/mm/aaaa): ");

        String fecha = scanner.nextLine();

        p.actualizarStockProducto(cantidad, "entrada");
        movimientos.add(new Movimiento(cantidad, "entrada", fecha, p));
    }

    public void registrarSalida() {
    Producto p = seleccionarProducto();
    if (p == null) return;
    System.out.print("Cantidad a retirar: ");
    int cantidad = Integer.parseInt(scanner.nextLine());
    System.out.print("Fecha (dd/mm/aaaa): ");
    String fecha = scanner.nextLine();

    if (p.getStock() >= cantidad) {
        p.actualizarStockProducto(cantidad, "salida");
        movimientos.add(new Movimiento(cantidad, "salida", fecha, p));
        System.out.println("La salida fue registrada correctamente.");
    } else {
        System.out.println("No hay stock suficiente, no se puede registrar la salida.");
         }

    }

    public void verInventario() {
        System.out.println("\n--- ESTADO DEL INVENTARIO ---");
        for (Producto p : productos) {
            System.out.println(p);
        }
    }

    public void verHistorial() {
        System.out.println("\n--- HISTORIAL DE MOVIMIENTOS ---");
        if (movimientos.isEmpty()) {
            System.out.println("No hay movimientos registrados.");
        } else {
            for (Movimiento m : movimientos) {
                System.out.println(m);
            }
        }
    }

    private Producto seleccionarProducto() {
        System.out.println("\nProductos disponibles:");
        for (int i = 0; i < productos.size(); i++) {
            System.out.println((i + 1) + ". " + productos.get(i).getNombre());
        }
        System.out.print("Seleccione producto: ");
        int opcionElegida = Integer.parseInt(scanner.nextLine()) - 1;
        if (opcionElegida < 0 || opcionElegida >= productos.size()) {
            System.out.println("Producto no válido.");
            return null;
        }
        return productos.get(opcionElegida);
    }
}