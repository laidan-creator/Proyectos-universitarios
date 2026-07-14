// Archivo comentado: se agregaron explicaciones adicionales sin cambiar la lógica.
package proyecto.vista;
import proyecto.controller.SaludController;
import proyecto.modelo.*;
import proyecto.util.Entrada;
import java.time.*;
import java.util.*;

/**
 * Vista para listar, crear y cancelar citas médicas
 *
 * Solo permite eliminar citas futuras, tal como pide el proyecto y no intenten cambiar eso
 * Las validaciones de fecha están aquí porque dependen directamente de lo que ingresa el usuario
 */

// Esta clase reúne datos o funciones relacionadas para una parte del programa.
public class CitaVista { 
    private final SaludController c;
    private final Scanner s;
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
// Aquí se guarda un valor dentro de una variable.
    public CitaVista(SaludController c,Scanner s){this.c=c;this.s=s;}
    
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
    public void mostrar(){
        while(true){
            AplicacionVista.cabecera("3. GESTIÓN DE CITAS MÉDICAS");
            listar(c.citasOrdenadas());
            System.out.println("[1] Programar nueva cita\n[2] Cancelar/eliminar cita futura\n[3] Regresar");
            int op=Entrada.entero(s,"> Seleccione: ",1,3);if(op==1)crear();else if(op==2)eliminar();else return;
        }
    }
    
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
    private void listar(List<Cita> l){
        if(l.isEmpty())System.out.println("No hay citas.");
        else l.forEach(x->System.out.println(x.getCodigo()+" | "+x.getTitulo()+" | "+x.getMedico().getNombre()+" | "+x.getFechaHora().format(Entrada.FECHA_HORA)));
    }
    
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
    private void crear(){
        if(c.medicos().isEmpty()){
            System.out.println("Primero debe registrar un médico.");
            Entrada.pausa(s);
            return;
        }

// Aquí se guarda un valor dentro de una variable.
        String t=Entrada.texto(s,"Título de la cita: ");
// Aquí se guarda un valor dentro de una variable.
        for(int i=0;i<c.medicos().size();i++)System.out.println("["+(i+1)+"] "+c.medicos().get(i).descripcion());
// Aquí se guarda un valor dentro de una variable.
        Medico m=c.medicos().get(Entrada.entero(s,"Seleccione médico: ",1,c.medicos().size())-1);
        // No dejamos programar una cita en el pasado. Una máquina del tiempo no estaba en el alcance.
// Aquí se guarda un valor dentro de una variable.
        LocalDateTime f;do{f=LocalDateTime.of(Entrada.fecha(s,"Fecha de la cita"),Entrada.hora(s,"Hora de la cita"));
        if(!f.isAfter(LocalDateTime.now()))System.out.println("La cita debe estar en el futuro.");
    }
    
    while(!f.isAfter(LocalDateTime.now()));
// Aquí se guarda un valor dentro de una variable.
    Cita cita=new Cita(t,m,f);
    c.agregarCita(cita);
    System.out.println("¡Éxito! Cita programada: "+cita.getCodigo()+" | "+f.format(Entrada.FECHA_HORA));
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
// Aquí se guarda un valor dentro de una variable.
    Entrada.pausa(s);} private void eliminar(){List<Cita> futuras=c.citasFuturas();
        listar(futuras);
        if(futuras.isEmpty()){Entrada.pausa(s);return;
        }
        
// Aquí se guarda un valor dentro de una variable.
        String id=Entrada.texto(s,"ID de la cita futura a eliminar: ");
// Aquí se guarda un valor dentro de una variable.
        Cita cita=futuras.stream().filter(x->x.getCodigo().equalsIgnoreCase(id)).findFirst().orElse(null);
        if(cita==null)System.out.println("Cita futura no encontrada.");
        else if(Entrada.confirmar(s,"¿Confirmar cancelación de "+cita.getCodigo()+" - "+cita.getTitulo()+"?")){
            c.eliminarCita(cita);System.out.println("Cita cancelada correctamente.");
        }
        
        Entrada.pausa(s);
    }

}