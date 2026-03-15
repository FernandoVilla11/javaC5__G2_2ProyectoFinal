import java.util.Scanner;

public class App {

    private static String nombre = "N/A";
    private static double precio = 0.0;
    private static int cantidad = 0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            mostrarMenu();
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    registrarProducto(sc);
                    break;
                case 2:
                    mostrarProducto();
                    break;
                case 3:
                    calcularValorInventario();
                    break;
                case 4:
                    mostrarResumen();
                    break;
                case 5:
                    limpiarDatos();
                    break;
                case 0:
                    System.out.println("Saliendo del sistema...");
                default:
                    System.out.println("opción inválida, intente de nuevo");
            }
        } while (opcion != 0);

        sc.close();
            
    }
        
    //Menú
    public static void mostrarMenu() {
        System.out.println("\n--- Sistema de Gestión de Productos ---");
        System.out.println("1. Registrar nuevo producto");
        System.out.println("2. Mostrar información del producto actual");
        System.out.println("3. Calcular valor total del inventario");
        System.out.println("4. Mostrar resumen completo del producto");
        System.out.println("5. Limpiar datos del producto actual");
        System.out.println("0. Salir");
        System.out.print("Ingrese su opción: ");
    }

    //Registar producto
    public static void registrarProducto(Scanner sc) {
        if (!nombre.equals("N/A")) {
            System.out.print("Ya existe un producto registrado. Desea sobrescribirlo? (s/n): ");
            String respuesta = sc.nextLine();
            if (!respuesta.equalsIgnoreCase("s")) {
                System.out.println("Registro cancelado");
                return;
            }
        }

        System.out.print("Ingrese nombre del producto: ");
        String nuevoNombre = sc.nextLine();

        System.out.print("Ingrese precio por unidad: ");
        double nuevoPrecio = sc.nextDouble();

        System.out.print("Ingrese cantidad en inventario: ");
        int nuevaCantidad = sc.nextInt();
        sc.nextLine();

        if (validarNombre(nuevoNombre) && validarPrecio(nuevoPrecio) && validarCantidad(nuevaCantidad)) {
            nombre = nuevoNombre;
            precio = nuevoPrecio;
            cantidad = nuevaCantidad;
            System.out.println("Producto registrado exitosamente");
        } else {
            System.out.println("Error: Datos invalidos, registro cancelado");
        }
    }

    //mostrar producto
    public static void mostrarProducto() {
        if (nombre.equals("N/A")) {
            System.out.println("No hay datos de producto registrados actualmente.");
        } else {
            System.out.println("Producto: " + nombre);
            System.out.println("Precio Unitario: $" + precio);
            System.out.println("Cantidad: " + cantidad);
        }
    }

    //Calcular valor inventario
    public static double calcularValorInventario() {
        if (nombre.equals("N/A")) {
            System.out.println("No hay datos del producto");
            return 0.0;
        }
        double valorTotal = precio * cantidad;
        System.out.printf("Valor total del inventario: $%.2f%n", valorTotal);
        return valorTotal;
    }

    //Mostrar resumen
    public static void mostrarResumen() {
        if (nombre.equals("N/A")) {
            System.out.println("No hay datos de producto registrados.");
            return;
        }

        double valorTotal = calcularValorInventario();
        String estadoInventario;

        if (cantidad < 5) {
            estadoInventario = "Inventario bajo";
        } else if (cantidad <= 20) {
            estadoInventario = "Inventario suficiente";
        } else {
            estadoInventario = "Inventario alto";
        }

        System.out.println("\n--- Resumen del Producto ---");
        System.out.println("Nombre: " + nombre);
        System.out.printf("Precio Unitario: $%.2f%n", precio);
        System.out.println("Cantidad en Inventario: " + cantidad);
        System.out.printf("Valor Total en Inventario: $%.2f%n", valorTotal);
        System.out.println("Estado del Inventario: " + estadoInventario);
    }

    // Limpiar datos
    public static void limpiarDatos() {
        nombre = "N/A";
        precio = 0.0;
        cantidad = 0;
        System.out.println("Los datos del producto actual han sido borrados exitosamente.");
    }

    // Validar precio
    public static boolean validarPrecio(double p) {
        return p > 0;        
    }

    //Validar cantidad
    public static boolean validarCantidad(int c) {
        return c >= 0;
    }

    //Validar nombre
    public static boolean validarNombre(String n) {
        return n != null && !n.trim().isEmpty();
    }
    
}