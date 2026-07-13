// Archivo comentado: se agregaron explicaciones adicionales sin cambiar la lógica.
package proyecto.modelo;
import java.time.LocalDate;

/**
 * Representa una actividad física realizada por el usuario
 *
 * Guardamos fecha, tipo, duración y horario.
 * 
 * Nota para mi yo del futuro: si un día aparece una actividad con duración negativa, el problema no debería arreglarse a puñetes y menos con las cosas;
 * revisa las otras clases y muy, muy, muuuuy probablemente la entrada ya se validó en la vista
 */
// Esta clase reúne datos o funciones relacionadas para una parte del programa.
public class ActividadFisica extends EntidadConCodigo {
// Aquí se guarda un valor dentro de una variable.
    private static int secuencia=1; private LocalDate fecha;
    private String actividad,horario; private int duracion;
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
    public ActividadFisica(LocalDate f,String a,int d,String h){super(String.format("A-%03d",secuencia++));
// Aquí se guarda un valor dentro de una variable.
    fecha=f;
// Aquí se guarda un valor dentro de una variable.
    actividad=a;
// Aquí se guarda un valor dentro de una variable.
    duracion=d;
// Aquí se guarda un valor dentro de una variable.
    horario=h;
}

// Este método realiza una tarea específica cuando otra parte del programa lo llama.
public LocalDate getFecha(){return fecha;}

// Este método realiza una tarea específica cuando otra parte del programa lo llama.
// Aquí se guarda un valor dentro de una variable.
public void setFecha(LocalDate v){fecha=v;}

// Este método realiza una tarea específica cuando otra parte del programa lo llama.
public String getActividad(){return actividad;} 

// Este método realiza una tarea específica cuando otra parte del programa lo llama.
// Aquí se guarda un valor dentro de una variable.
public void setActividad(String v){actividad=v;}

// Este método realiza una tarea específica cuando otra parte del programa lo llama.
public int getDuracion(){return duracion;}

// Este método realiza una tarea específica cuando otra parte del programa lo llama.
// Aquí se guarda un valor dentro de una variable.
public void setDuracion(int v){duracion=v;}

// Este método realiza una tarea específica cuando otra parte del programa lo llama.
public String getHorario(){return horario;}

// Este método realiza una tarea específica cuando otra parte del programa lo llama.
// Aquí se guarda un valor dentro de una variable.
public void setHorario(String v){horario=v;}


// Este método realiza una tarea específica cuando otra parte del programa lo llama.
@Override public String descripcion(){
    return getCodigo()+" | "+fecha+" | "+actividad+" | "+duracion+" min | "+horario;
}
}