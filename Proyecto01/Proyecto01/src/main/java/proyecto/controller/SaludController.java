// Archivo comentado: se agregaron explicaciones adicionales sin cambiar la lógica.
package proyecto.controller;
import proyecto.modelo.*;
import java.time.*;
import java.util.*;

/**
 * Controlador de las operaciones de salud de un perfil
 *
 * Centraliza el acceso a medicamentos, médicos, citas, actividades y notas
 * La vista pide; el controlador coordina; el modelo guarda. MVC intenta mantener la paz "Creo"
 */

// Esta clase reúne datos o funciones relacionadas para una parte del programa.
public class SaludController {
    private final Perfil perfil;
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
    public SaludController(Perfil p){
// Aquí se guarda un valor dentro de una variable.
        perfil=p;
    }

// Este método realiza una tarea específica cuando otra parte del programa lo llama.
 public List<Medicamento> medicamentos(){
    return perfil.getMedicamentos();
}

// Búsqueda por código sin importar mayúsculas/minúsculas.
// Devuelve null si no existe; las vistas ya saben cómo informar ese caso.
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
public Medicamento buscarMedicamento(String id){
// Este ciclo repite las instrucciones varias veces.
    for (Medicamento elemento : medicamentos()) {
// Si la condición es verdadera, se ejecuta el bloque de abajo.
            if (elemento.getCodigo().equalsIgnoreCase(id)) {
                return elemento;
            }
        }
        return null;
}

// Este método realiza una tarea específica cuando otra parte del programa lo llama.
public void agregarMedicamento(Medicamento m){
    medicamentos().add(m);
} 

// Este método realiza una tarea específica cuando otra parte del programa lo llama.
public boolean eliminarMedicamento(Medicamento m){
    return medicamentos().remove(m);
} 

// Este método realiza una tarea específica cuando otra parte del programa lo llama.
public boolean registrarToma(Medicamento m,LocalDateTime f){
    return m.registrarToma(new RegistroToma(f));
}

// Este método realiza una tarea específica cuando otra parte del programa lo llama.
 public List<Medico> medicos(){
    return perfil.getMedicos();
} 

// Este método realiza una tarea específica cuando otra parte del programa lo llama.
public Medico buscarMedico(String id){
// Este ciclo repite las instrucciones varias veces.
    for (Medico elemento : medicos()) {
// Si la condición es verdadera, se ejecuta el bloque de abajo.
            if (elemento.getCodigo().equalsIgnoreCase(id)) {
                return elemento;
            }
        }
        return null;
} 

// Este método realiza una tarea específica cuando otra parte del programa lo llama.
public void agregarMedico(Medico m){
    medicos().add(m);
} 

// Este método realiza una tarea específica cuando otra parte del programa lo llama.
public boolean eliminarMedico(Medico m){
    return medicos().remove(m);
}

// Este método realiza una tarea específica cuando otra parte del programa lo llama.
 public List<Cita> citasOrdenadas(){
    return perfil.getCitas().stream().sorted(Comparator.comparing(Cita::getFechaHora)).toList();
} 

// Esta lista filtrada es importante: el requisito solo permite cancelar citas futuras.
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
public List<Cita> citasFuturas(){
    return perfil.getCitas().stream().filter(Cita::esFutura).sorted(Comparator.comparing(Cita::getFechaHora)).toList();
} 

// Este método realiza una tarea específica cuando otra parte del programa lo llama.
public void agregarCita(Cita c){
    perfil.getCitas().add(c);
} 

// Este método realiza una tarea específica cuando otra parte del programa lo llama.
public boolean eliminarCita(Cita c){
    return perfil.getCitas().remove(c);
}

// Este método realiza una tarea específica cuando otra parte del programa lo llama.
 public List<ActividadFisica> actividadesOrdenadas(){
    return perfil.getActividades().stream().sorted(Comparator.comparing(ActividadFisica::getFecha).reversed()).toList();
}
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
public void agregarActividad(ActividadFisica a){
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
    perfil.getActividades().add(a);} public List<NotaSalud> notasOrdenadas(){
        return perfil.getNotas().stream().sorted(Comparator.comparing(NotaSalud::getFechaHora).reversed()).toList();
    }
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
    public void agregarNota(NotaSalud n){
        perfil.getNotas().add(n);
    }
}