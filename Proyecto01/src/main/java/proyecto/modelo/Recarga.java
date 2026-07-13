// Archivo comentado: se agregaron explicaciones adicionales sin cambiar la lógica.
package proyecto.modelo;
import java.time.LocalDateTime;

/**
 *Registro inmutable de una recarga de inventario
 *Pocos datos, sin setters y sin necesidad de escribir veinte líneas ceremoniales para guardar dos valores
 */

// Este método realiza una tarea específica cuando otra parte del programa lo llama.
public record Recarga(int cantidad, LocalDateTime fechaHora) {
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
    public Recarga(int cantidad){this(cantidad,LocalDateTime.now());

    }
}