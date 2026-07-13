// Archivo comentado: se agregaron explicaciones adicionales sin cambiar la lógica.
package proyecto.modelo;
import java.time.LocalDateTime;


//Cita médica programada

// Esta clase reúne datos o funciones relacionadas para una parte del programa.
public class Cita extends EntidadConCodigo {
// Aquí se guarda un valor dentro de una variable.
    private static int secuencia=1;
    private String titulo;
    private Medico medico;
    private LocalDateTime fechaHora;
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
    public Cita(String t,Medico m,LocalDateTime f){
        super(String.format("C-%02d",secuencia++));
// Aquí se guarda un valor dentro de una variable.
        titulo=t;medico=m;fechaHora=f;
    }

// Este método realiza una tarea específica cuando otra parte del programa lo llama.
    public String getTitulo(){return titulo;}

// Este método realiza una tarea específica cuando otra parte del programa lo llama.
// Aquí se guarda un valor dentro de una variable.
    public void setTitulo(String v){titulo=v;}
    
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
    public Medico getMedico(){return medico;}
    
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
// Aquí se guarda un valor dentro de una variable.
    public void setMedico(Medico v){medico=v;}
    
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
    public LocalDateTime getFechaHora(){return fechaHora;}
    
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
// Aquí se guarda un valor dentro de una variable.
    public void setFechaHora(LocalDateTime v){fechaHora=v;}
    
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
    public boolean esFutura(){
        return fechaHora.isAfter(LocalDateTime.now());
    }
    
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
    @Override public String descripcion(){
        return getCodigo()+" | "+titulo+" | "+medico.getNombre()+" | "+fechaHora;
    }
}