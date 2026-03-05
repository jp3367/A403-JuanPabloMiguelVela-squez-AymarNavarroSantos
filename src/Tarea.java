/**
 Clase que representa una tarea en el gestor de tareas.
 @author Juan Pablo Miguel Velásquez
 @version 1.0
 */
public class Tarea { private String descripcion; private boolean completada;

    /** Constructor.
     * @param descripcion Texto de la tarea */
    public Tarea(String descripcion) {
        this.descripcion = descripcion; this.completada = false;
    }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String d) { this.descripcion = d; } public boolean isCompletada() { return completada; }
    public void setCompletada(boolean c) { this.completada = c; }

    @Override
    public String toString() {
        return "[" + (completada ? "X" : " ") + "] " + descripcion;
    }
}
