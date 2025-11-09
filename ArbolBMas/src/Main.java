import java.util.Scanner;

public class Main {
    private static ArbolBMas arbol;
    private static Scanner in;

    public static void main(String[] args) {
        in = new Scanner(System.in);
        int orden = 3;
        arbol = new ArbolBMas(orden);

        menu();

        in.close();
    }

    private static void menu() {
        int opcion;
        do {
            System.out.println("\n===== MENU ARBOL B+ =====");
            System.out.println("1) Insertar llave");
            System.out.println("2) Buscar llave");
            System.out.println("3) Imprimir estructura del arbol");
            System.out.println("0) Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = leerEntero();

            switch (opcion) {
                case 1 -> opcionInsertar();
                case 2 -> opcionBuscar();
                case 3 -> opcionImprimirArbol();
                case 0 -> System.out.println("Saliendo del programa...");
                default -> System.out.println("Opción invalida, intente de nuevo.");
            }
        } while (opcion != 0);
    }

    private static void opcionInsertar() {
        System.out.println("\n--- Insertar ---");
        System.out.print("Digite la llave (entero): ");
        int llave = leerEntero();

        arbol.insertar(llave); 
        System.out.println(">> Llave insertada en el árbol.");
    }

    private static void opcionBuscar() {
        System.out.println("\n--- Buscar ---");
        System.out.print("Digite la llave que desea buscar: ");
        int llave = leerEntero();

        boolean existe = arbol.buscar(llave);

        if (existe) {
            System.out.println(">> La llave " + llave + " SI se encuentra en el arbol.");
        } else {
            System.out.println(">> La llave " + llave + " NO se encuentra en el arbol.");
        }
    }

    private static void opcionImprimirArbol() {
        System.out.println("\n--- Estructura del arbol ---");
        arbol.imprimirArbol();
    }

    private static int leerEntero() {
        while (true) {
            String linea = in.nextLine().trim();
            try {
                return Integer.parseInt(linea);
            } catch (NumberFormatException e) {
                System.out.print("Por favor digite un numero entero valido: ");
            }
        }
    }
}
