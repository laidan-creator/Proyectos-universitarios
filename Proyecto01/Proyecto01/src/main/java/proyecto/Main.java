// Archivo comentado: se agregaron explicaciones adicionales sin cambiar la lógica.
package proyecto;
import proyecto.vista.AplicacionVista;


// Esta clase reúne datos o funciones relacionadas para una parte del programa.
public final class Main {
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
    private Main() { }
    /** Inicia la aplicación de consola. @param args argumentos no utilizados */
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
    public static void main(String[] args) { new AplicacionVista().iniciar(); }
}