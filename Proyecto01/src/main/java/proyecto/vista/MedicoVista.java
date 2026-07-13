// Archivo comentado: se agregaron explicaciones adicionales sin cambiar la lógica.
package proyecto.vista; 
import proyecto.controller.SaludController; 
import proyecto.modelo.Medico; 
import proyecto.util.Entrada; 
import java.util.Scanner; 

/**
 * Vista para administrar médicos
 *
 * Permite listar, agregar y eliminar. Antes de borrar se revisan citas futuras, porque borrar un médico que todavía tiene una cita sería una pequeña estupidez
 */

// Esta clase reúne datos o funciones relacionadas para una parte del programa.
public class MedicoVista {
    private final SaludController c; 
    private final Scanner s; 
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
// Aquí se guarda un valor dentro de una variable.
    public MedicoVista(SaludController c,Scanner s){this.c=c;this.s=s;}

// Este método realiza una tarea específica cuando otra parte del programa lo llama.
    public void mostrar(){
        while(true){
            AplicacionVista.cabecera("2. GESTIÓN DE MÉDICOS");
            listar();
            System.out.println("[1] Agregar médico\n[2] Eliminar médico\n[3] Regresar");
            int op=Entrada.entero(s,"> Seleccione: ",1,3);if(op==1)agregar();
            else if(op==2)eliminar();else return;
        }
    }
    
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
    private void listar(){
        if(c.medicos().isEmpty())System.out.println("No hay médicos registrados.");
        else c.medicos().forEach(m->System.out.println(m.descripcion()));
    }
    
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
    private void agregar(){
// Aquí se guarda un valor dentro de una variable.
        String n=Entrada.texto(s,"Nombre completo: ");
// Aquí se guarda un valor dentro de una variable.
        String e=Entrada.texto(s,"Especialidad: ");
// Aquí se guarda un valor dentro de una variable.
        String t=Entrada.texto(s,"Teléfono: ");
// Aquí se guarda un valor dentro de una variable.
        String em=Entrada.emailOpcional(s,"Email: ");
// Aquí se guarda un valor dentro de una variable.
        String d=Entrada.texto(s,"Dirección de consulta: ");
// Aquí se guarda un valor dentro de una variable.
        Medico m=new Medico(n,e,t,em,d);
        c.agregarMedico(m);
        System.out.println("¡Éxito! Médico registrado con ID "+m.getCodigo()+".");
        Entrada.pausa(s);
    }
    
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
    private void eliminar(){
        listar();if(c.medicos().isEmpty())return;
// Aquí se guarda un valor dentro de una variable.
        Medico m=c.buscarMedico(Entrada.texto(s,"ID del médico: "));
        if(m==null)System.out.println("Médico no encontrado.");
        else if(Entrada.confirmar(s,"¿Eliminar a "+m.getNombre()+"?")){
            // Protegemos la integridad de las citas futuras.
            // Borrar al médico aquí y dejar la cita apuntando al vacío sería código para el basurero.
            boolean usado=c.citasFuturas().stream().anyMatch(x->x.getMedico()==m);
            if(usado)System.out.println("No se puede eliminar: tiene una cita futura asociada.");
            else {c.eliminarMedico(m);
                System.out.println("Médico eliminado.");
            }
        }
        
        Entrada.pausa(s);
    }

}