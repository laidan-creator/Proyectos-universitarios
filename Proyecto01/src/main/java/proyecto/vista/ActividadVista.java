// Archivo comentado: se agregaron explicaciones adicionales sin cambiar la lógica.
package proyecto.vista; 
import proyecto.controller.SaludController; 
import proyecto.modelo.ActividadFisica; 
import proyecto.util.Entrada; 
import java.time.LocalDate; 
import java.util.Scanner;

/**
 * Vista encargada de mostrar y registrar actividades físicas
 *
 * Esta clase habla con el usuario y delega el almacenamiento al controlador
 * La idea es que la vista no se crea dueña del código
 *  y empiece a modificar listas por su cuenta
 */

// Esta clase reúne datos o funciones relacionadas para una parte del programa.
public class ActividadVista {
    private final SaludController c; 
    private final Scanner s; 
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
// Aquí se guarda un valor dentro de una variable.
    public ActividadVista(SaludController c,Scanner s){this.c=c;this.s=s;} 
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
    public void mostrar(){
        while(true){
            AplicacionVista.cabecera("4. ACTIVIDAD FÍSICA");
            c.actividadesOrdenadas().forEach(a->System.out.println(a.getFecha().format(Entrada.FECHA)+" | "+a.getActividad()+" | "+a.getDuracion()+" min | "+a.getHorario()));
            System.out.println("[1] Registrar nueva actividad\n[2] Regresar");
            if(Entrada.entero(s,"> Seleccione: ",1,2)==2)return;crear();
        }
    }
    
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
    private void crear(){
        LocalDate f;
        // La actividad puede ser de hoy o del pasado, nunca del futuro.
        // Si mañana corriste 10 km, felicidades por la precognición, pero el sistema no lo acepta.
        do{
// Aquí se guarda un valor dentro de una variable.
            f=Entrada.fecha(s,"Fecha de la actividad");
        if(f.isAfter(LocalDate.now()))System.out.println("La fecha no puede ser futura.");
    }
    while(f.isAfter(LocalDate.now()));
    String[] tipos={
        "Caminar","Trotar","Correr","Funcional","Crossfit","Entrenamiento de pesas","Nadar"};
        
// Aquí se guarda un valor dentro de una variable.
        for(int i=0;i<tipos.length;i++)System.out.println("["+(i+1)+"] "+tipos[i]);
// Aquí se guarda un valor dentro de una variable.
        String tipo=tipos[Entrada.entero(s,"Actividad: ",1,7)-1];
// Aquí se guarda un valor dentro de una variable.
        int dur=Entrada.positivo(s,"Duración en minutos: ");
// Aquí se guarda un valor dentro de una variable.
        String[] horarios={"Mañana","Tarde","Noche"};
// Aquí se guarda un valor dentro de una variable.
        for(int i=0;i<3;i++)System.out.println("["+(i+1)+"] "+horarios[i]);String h=horarios[Entrada.entero(s,"Horario: ",1,3)-1];
        c.agregarActividad(new ActividadFisica(f,tipo,dur,h));System.out.println("¡Éxito! Actividad registrada correctamente.");Entrada.pausa(s);
    }
 }