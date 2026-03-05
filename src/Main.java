import java.util.Scanner;

/**
 Clase principal
 @author Juan Pablo Miguel Velásquez y Aymar Navarro Santos
 @version 1.0
 */
public class Main {
    public static void main(String[] args) { GestorTareas gestor = new GestorTareas(); Scanner scanner = new Scanner(System.in); int opcion;
        do {
            System.out.println("===== GESTOR DE TAREAS ====="); System.out.println("1. Añadir tarea");
            System.out.println("2. Listar tareas");
            System.out.println("3. Completar tarea"); System.out.println("0. Salir");
            System.out.print("Elige una opción: ");
            opcion = scanner.nextInt(); scanner.nextLine();
            switch (opcion) {
                case 1: System.out.print("Descripción: "); gestor.añadirTarea(scanner.nextLine());
                break;
                case 2: gestor.mostrarTareas();
                break;
                case 3: gestor.mostrarTareas();
                    System.out.print("Número de tarea: "); gestor.completarTarea(scanner.nextInt());
                    break;
                    case 0: System.out.println("¡Hasta luego!");
                    break;
                    default: System.out.println("Opción no válida.");

            }
        } while (opcion != 0); scanner.close();
    }
}
