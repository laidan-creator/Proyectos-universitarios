// Archivo comentado: se agregaron explicaciones adicionales sin cambiar la lógica.
package proyecto.modelo;
import java.util.ArrayList; import java.util.List;

/**
 * Perfil de una persona dentro de la aplicación
 *
 * Cada perfil agrupa sus propios medicamentos, médicos, citas, actividades y notas
 * Esto evita mezclar los datos con los de otra persona y crear una mezcla horrible
 */


// Esta clase reúne datos o funciones relacionadas para una parte del programa.
public class Perfil extends EntidadConCodigo {
// Aquí se guarda un valor dentro de una variable.
 private static int secuencia=1;
 private String nombre,relacion,email;
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
// Aquí se guarda un valor dentro de una variable.
 private final List<Medicamento> medicamentos=new ArrayList<>();
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
// Aquí se guarda un valor dentro de una variable.
 private final List<Medico> medicos=new ArrayList<>();
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
// Aquí se guarda un valor dentro de una variable.
 private final List<Cita> citas=new ArrayList<>();
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
// Aquí se guarda un valor dentro de una variable.
 private final List<ActividadFisica> actividades=new ArrayList<>();
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
// Aquí se guarda un valor dentro de una variable.
 private final List<NotaSalud> notas=new ArrayList<>();
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
 public Perfil(String n,String r,String e){super(String.format("P-%03d",secuencia++));
 nombre=n;relacion=r;email=e==null?"":e;
}

// Este método realiza una tarea específica cuando otra parte del programa lo llama.
 public String getNombre(){return nombre;}
 
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
// Aquí se guarda un valor dentro de una variable.
 public void setNombre(String v){nombre=v;}
 
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
 public String getRelacion(){return relacion;}
 
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
// Aquí se guarda un valor dentro de una variable.
 public void setRelacion(String v){relacion=v;}
 
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
 public String getEmail(){return email;}
 
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
// Aquí se guarda un valor dentro de una variable.
 public void setEmail(String v){email=v;}

// Este método realiza una tarea específica cuando otra parte del programa lo llama.
 public List<Medicamento> getMedicamentos(){return medicamentos;}
 
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
 public List<Medico> getMedicos(){return medicos;}
 
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
 public List<Cita> getCitas(){return citas;}
 
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
 public List<ActividadFisica> getActividades(){return actividades;}
 
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
 public List<NotaSalud> getNotas(){return notas;}

 @Override
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
 public String descripcion(){
    return getCodigo()+" | "+nombre+" | "+relacion+" | "+(email.isBlank()?"Sin email":email);
}
}
