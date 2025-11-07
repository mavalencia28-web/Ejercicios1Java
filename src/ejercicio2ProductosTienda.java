import java.util.Scanner;

public class ejercicio2ProductosTienda { public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Vector con los nombres de 6 productos
        String[] productos = {"Cuaderno", "Lapiz", "Borrador", "Corrector", "Hoja", "Tijeras"};

        int opcion;

        do {
            System.out.println("\n=== MENÚ DE TIENDA ===");
            System.out.println("1. Mostrar lista de productos");
            System.out.println("2. Buscar producto");
            System.out.println("3. Marcar producto como 'Agotado'");
            System.out.println("4. Salir");
            System.out.print("Elija una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar el buffer

            switch (opcion) {
                case 1:
                    //Mostrar lista completa
                    System.out.println("\nLista de productos:");
                    for (int i = 0; i < productos.length; i++) {
                        System.out.println((i + 1) + ". " + productos[i]);
                    }
                    break;

                case 2:
                    //Buscar un producto
                    System.out.print("\nIngrese el nombre del producto a buscar: ");
                    String nombreBuscar = sc.nextLine();
                    boolean encontrado = false;

                    for (String producto : productos) {
                        if (producto.equalsIgnoreCase(nombreBuscar)) {
                            System.out.println("El producto '" + nombreBuscar + "' está disponible.");
                            encontrado = true;
                            break;
                        }
                    }

                    if (!encontrado) {
                        System.out.println("El producto '" + nombreBuscar + "' no está disponible.");
                    }
                    break;

                case 3:
                    //producto agotado
                    System.out.print("\nIngrese el nombre del producto que desea marcar como agotado: ");
                    String nombreEliminar = sc.nextLine();
                    boolean reemplazado = false;

                    for (int i = 0; i < productos.length; i++) {
                        if (productos[i].equalsIgnoreCase(nombreEliminar)) {
                            productos[i] = "Agotado";
                            reemplazado = true;
                            System.out.println("El producto '" + nombreEliminar + "' ha sido marcado como 'Agotado'.");
                            break;
                        }
                    }

                    if (!reemplazado) {
                        System.out.println("No se encontró el producto '" + nombreEliminar + "'.");
                    }
                    break;

                case 4:
                    //salir
                    System.out.println("\nSaliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción no válida, intente nuevamente.");
            }
        } while (opcion != 4);

        sc.close();
    }
}
