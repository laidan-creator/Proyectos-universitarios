// Archivo comentado: se agregaron explicaciones adicionales sin cambiar la lógica.
package proyecto.modelo;
import java.time.LocalDateTime;

/**
 * Nota libre sobre el estado de salud del usuario
 *
 * La fecha se captura automáticamente cuando se usa el constructor corto
 * El constructor con fecha existe principalmente para cargar datos iniciales
 */

// Esta clase reúne datos o funciones relacionadas para una parte del programa.
public class NotaSalud extends EntidadConCodigo {
// Aquí se guarda un valor dentro de una variable.
    private static int secuencia=1;
    private final LocalDateTime fechaHora;
    private String descripcion;
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
    public NotaSalud(String d){
        this(d,LocalDateTime.now());
    }
    
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
    public NotaSalud(String d,LocalDateTime f){
// Aquí se guarda un valor dentro de una variable.
        super(String.format("N-%03d",secuencia++));descripcion=d;fechaHora=f;
    }
    
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
    public LocalDateTime getFechaHora(){return fechaHora;}
    
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
    public String getDescripcion(){return descripcion;}
    
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
// Aquí se guarda un valor dentro de una variable.
    public void setDescripcion(String v){descripcion=v;}
    
    @Override
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
    public String descripcion(){
        return getCodigo()+" | "+fechaHora+" | "+descripcion;
    }
}