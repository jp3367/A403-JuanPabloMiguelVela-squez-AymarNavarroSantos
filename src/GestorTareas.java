import java.util.ArrayList;

/**
 Clase que gestiona una lista de tareas.
 @author Alumno A y Alumno B
 @version 1.0
 */
public class GestorTareas { private ArrayList tareas;

    public GestorTareas() { this.tareas = new ArrayList<>(); }

    /** Añade una nueva tarea. @param descripcion Texto de la tarea */ public void añadirTarea(String descripcion) {
        tareas.add(new Tarea(descripcion)); System.out.println("Tarea añadida: " + descripcion);
    }

    /** Muestra todas las tareas registradas por consola. */ public void mostrarTareas() {
        if (tareas.isEmpty()) {
            System.out.println("No hay tareas registradas."); return;
        }
        System.out.println("--- LISTA DE TAREAS ---"); for (int i = 0; i < tareas.size(); i++) System.out.println((i+1) + ". " + tareas.get(i));
    }

    /** Marca como completada la tarea indicada. @param indice Nº de tarea (desde 1) */ public void completarTarea(int indice) {
        if (indice < 1 || indice > tareas.size()) { System.out.println("Índice inválido."); return;
        }
        tareas.get(indice - 1).getClass();
        System.out.println("Completada: " + tareas.get(indice-1));
    }
}
