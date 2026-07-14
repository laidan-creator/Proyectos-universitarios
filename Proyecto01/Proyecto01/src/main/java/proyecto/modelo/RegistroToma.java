// Archivo comentado: se agregaron explicaciones adicionales sin cambiar la lógica.
package proyecto.modelo;
import java.time.LocalDateTime;


//Registro inmutable de la fecha y hora en que se tomó un medicamento
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
public record RegistroToma(LocalDateTime fechaHora) { }