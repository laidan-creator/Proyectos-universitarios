// Archivo comentado: se agregaron explicaciones adicionales sin cambiar la lógica.
package proyecto.vista;
import proyecto.controller.SaludController;
import proyecto.modelo.NotaSalud;
import proyecto.util.Entrada;
import java.util.Scanner; 

/**
 * Vista para consultar y registrar notas de salud
 *
 * La nota recibe automáticamente la fecha y hora del sistema; el usuario solo escribe
 * la descripción, porque bastante tiene ya con explicar cómo se siente
 */

// Esta clase reúne datos o funciones relacionadas para una parte del programa.
public class NotaVista {
    private final SaludController c;
    private final Scanner s;
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
    public NotaVista(SaludController c,Scanner s){
// Aquí se guarda un valor dentro de una variable.
        this.c=c;this.s=s;
    }
    
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
    public void mostrar(){
        while(true){AplicacionVista.cabecera("5. NOTAS DE SALUD");
        c.notasOrdenadas().forEach(n->System.out.println(n.getFechaHora().format(Entrada.FECHA_HORA)+" | "+n.getDescripcion()));System.out.println("[1] Añadir nueva nota de salud\n[2] Regresar");
        if(Entrada.entero(s,"> Seleccione: ",1,2)==2)return;
// Aquí se guarda un valor dentro de una variable.
        String d=Entrada.texto(s,"Descripción de salud/síntomas: ");NotaSalud n=new NotaSalud(d);c.agregarNota(n);
        System.out.println("¡Éxito! Nota guardada automáticamente el "+n.getFechaHora().format(Entrada.FECHA_HORA)+".");
        Entrada.pausa(s);
    }
}
}