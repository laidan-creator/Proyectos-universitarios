// Archivo comentado: se agregaron explicaciones adicionales sin cambiar la lógica.
package proyecto.vista;
import proyecto.controller.SaludController; 
import proyecto.modelo.*;
import proyecto.util.Entrada; 
import java.time.*; 
import java.util.*;

/**
 * Vista de gestión de medicamentos
 *
 * Contiene el menú de medicamentos y coordina altas, bajas, tomas, recargas y alertas
 * Sí, es la vista más larga
 * Y sí, lo hice en varios días porque me estresé mucho
 * Pero cada operación está separada en métodos para que al menos se pueda entender, cosa que yo todavía no logro
 */

// Esta clase reúne datos o funciones relacionadas para una parte del programa.
public class MedicamentoVista {
    private final SaludController c;
    private final Scanner s; 
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
// Aquí se guarda un valor dentro de una variable.
    public MedicamentoVista(SaludController c,Scanner s){this.c=c;this.s=s;}

// Este método realiza una tarea específica cuando otra parte del programa lo llama.
 public void mostrar(){
    while(true){AplicacionVista.cabecera("1. ADMINISTRAR MEDICAMENTOS");
    System.out.println("[1] Lista de medicamentos activos\n[2] Añadir medicina\n[3] Eliminar medicina\n[4] Registrar toma\n[5] Recarga de medicina\n[6] Recordatorio de recarga\n[7] Regresar");
// Aquí se guarda un valor dentro de una variable.
    int op=Entrada.entero(s,"> Seleccione: ",1,7);
    switch(op){case 1->listar();case 2->agregar();
        case 3->eliminar();case 4->tomar();case 5->recargar();
        case 6->umbral();default->{return;

        }
    }
}
}
 
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
 private void imprimir(){if(c.medicamentos().isEmpty()){System.out.println("No hay medicamentos registrados.");return;}
 System.out.printf("%-9s | %-20s | %-12s | %-25s | %-10s%n","ID","NOMBRE","PRESENTACIÓN","FRECUENCIA","STOCK");
 System.out.println("----------------------------------------------------------------------------------------");
 for(Medicamento m:c.medicamentos())
    System.out.printf("%-9s | %-20s | %-12s | %-25s | %d%s%n",m.getCodigo(),m.getNombre(),m.getPresentacion(),m.getFrecuencia(),m.getStock(),m.tieneAlerta()?" ¡ALERTA!":"");
}
 
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
 private void listar(){
    AplicacionVista.cabecera("1.1. LISTA DE MEDICAMENTOS ACTIVOS");
    System.out.println("Se encontraron "+c.medicamentos().size()+" medicamentos activos.");
    imprimir();
// Aquí se guarda un valor dentro de una variable.
    long hoy=c.medicamentos().stream().flatMap(m->m.getTomas().stream()).filter(t->t.fechaHora().toLocalDate().equals(LocalDate.now())).count();
// Aquí se guarda un valor dentro de una variable.
    long alertas=c.medicamentos().stream().filter(Medicamento::tieneAlerta).count();
    System.out.println("\nEstadísticas rápidas:\n-> Total de dosis administradas hoy: "+hoy+"\n-> Alertas de inventario activas: "+alertas);
    Entrada.pausa(s);
}
 
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
 private void agregar(){
    AplicacionVista.cabecera("1.2. AÑADIR MEDICINA");
// Aquí se guarda un valor dentro de una variable.
    String nombre=Entrada.texto(s,"1. Nombre del medicamento: ");
// Aquí se guarda un valor dentro de una variable.
    int stock=Entrada.positivo(s,"2. Cantidad de unidades disponibles: ");
// Aquí se guarda un valor dentro de una variable.
    String[] pres={"Pastilla","Inyección","Solución","Gotas","Inhalador","Polvo"};
// Aquí se guarda un valor dentro de una variable.
    for(int i=0;i<pres.length;i++)System.out.println("["+(i+1)+"] "+pres[i]);
// Aquí se guarda un valor dentro de una variable.
    String presentacion=pres[Entrada.entero(s,"3. Presentación: ",1,6)-1];
// Aquí se guarda un valor dentro de una variable.
    String[] fs={"Cada día","Cada dos días","Días específicos de la semana","Cada X días","Cada X semanas","Cada X meses"};
// Aquí se guarda un valor dentro de una variable.
    for(int i=0;i<fs.length;i++)
        System.out.println("["+(i+1)+"] "+fs[i]);
// Aquí se guarda un valor dentro de una variable.
    int fo=Entrada.entero(s,"4. Frecuencia de consumo: ",1,6);
    String frecuencia=fs[fo-1];List<String> dias=new ArrayList<>();if(fo==3){
// Aquí se guarda un valor dentro de una variable.
        String raw=Entrada.texto(s,"> Días separados por comas (L,Ma,Mi,J,V,S,D): ");
// Aquí se guarda un valor dentro de una variable.
        Set<String> validos=Set.of("L","MA","MI","J","V","S","D");
        for(String x:raw.split(",")){
// Aquí se guarda un valor dentro de una variable.
            String d=x.trim().toUpperCase();if(validos.contains(d))dias.add(d);
        }
        if(dias.isEmpty()){
            System.out.println("No se ingresaron días válidos; se cancela el registro.");
            Entrada.pausa(s);return;
        }
    }
// Aquí se guarda un valor dentro de una variable.
    else if(fo>=4)frecuencia=frecuencia.replace("X",String.valueOf(Entrada.positivo(s,"> Ingrese el valor de X: ")));
// Aquí se guarda un valor dentro de una variable.
 int veces=Entrada.entero(s,"5. Frecuencia del día [1-3 tomas]: ",1,3);
// Aquí se guarda un valor dentro de una variable.
 List<String> horarios=new ArrayList<>();
// Aquí se guarda un valor dentro de una variable.
 for(int i=1;i<=veces;i++)horarios.add(Entrada.hora(s,"> Hora para la toma "+i).format(Entrada.HORA));
// Aquí se guarda un valor dentro de una variable.
 String dosis=Entrada.texto(s,"6. Dosis por toma (ej. 1 pastilla, 5ml): ");
// Aquí se guarda un valor dentro de una variable.
 Medicamento m=new Medicamento(nombre,stock,presentacion,frecuencia,dias,horarios,dosis);
 c.agregarMedicamento(m);System.out.println("\n¡Éxito! Medicamento registrado: "+m.descripcion());
 System.out.println("-> Horarios: "+String.join(", ",horarios)+" | Dosis: "+dosis);
 if(Entrada.confirmar(s,"¿Desea ver un resumen informativo básico?"))
    System.out.println("Información general: siga siempre la prescripción profesional y el prospecto del medicamento. La aplicación no sustituye consejo médico ni consulta servicios externos de IA.");
 Entrada.pausa(s);
}
 
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
 private Medicamento elegir(){
    imprimir();
    if(c.medicamentos().isEmpty())return null;
// Aquí se guarda un valor dentro de una variable.
    String id=Entrada.texto(s,"> Ingrese el ID del medicamento: ");
// Aquí se guarda un valor dentro de una variable.
    Medicamento m=c.buscarMedicamento(id);
    if(m==null)System.out.println("ID no encontrado.");
    return m;
}
 
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
 private void eliminar(){
// Aquí se guarda un valor dentro de una variable.
    AplicacionVista.cabecera("1.3. ELIMINAR MEDICINA");Medicamento m=elegir();
// Aquí se guarda un valor dentro de una variable.
    if(m!=null){System.out.println("¡ADVERTENCIA: ESTA ACCIÓN NO SE PUEDE DESHACER!");
    if(Entrada.confirmar(s,"¿Eliminar permanentemente "+m.getNombre()+"?")){
        c.eliminarMedicamento(m);
        System.out.println("Medicamento eliminado correctamente.");
    }
}
Entrada.pausa(s);
}
 
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
 private void tomar(){
// Aquí se guarda un valor dentro de una variable.
    AplicacionVista.cabecera("1.4. REGISTRAR TOMA");Medicamento m=elegir();
    if(m==null){Entrada.pausa(s);return;}
    System.out.println("Medicamento: "+m.getNombre()+" | Dosis: "+m.getDosis()+" | Stock: "+m.getStock());
    LocalDateTime fecha;
// Aquí se guarda un valor dentro de una variable.
    if(Entrada.confirmar(s,"¿Registrar con fecha y hora actuales del sistema?"))fecha=LocalDateTime.now();
// Aquí se guarda un valor dentro de una variable.
    else fecha=LocalDateTime.of(Entrada.fecha(s,"Fecha de la toma"),Entrada.hora(s,"Hora de la toma"));
    if(c.registrarToma(m,fecha))System.out.println("¡Éxito! Toma registrada el "+fecha.format(Entrada.FECHA_HORA)+". Nuevo stock: "+m.getStock());
    else System.out.println("No se pudo registrar: el medicamento no tiene stock.");
    Entrada.pausa(s);
}
 
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
 private void recargar(){
// Aquí se guarda un valor dentro de una variable.
    AplicacionVista.cabecera("1.5. RECARGA DE MEDICINA");Medicamento m=elegir();
    if(m==null){Entrada.pausa(s);return;}
// Aquí se guarda un valor dentro de una variable.
    int q=Entrada.positivo(s,"Cantidad de unidades a agregar: ");
    if(Entrada.confirmar(s,"¿Confirmar el ingreso de "+q+" unidades?")){
        m.recargar(q);System.out.println("Inventario actualizado. Nuevo stock: "+m.getStock());
        System.out.println("Historial de recargas: "+m.getRecargas().size()+" registro(s).");
    }
    Entrada.pausa(s);
}
 
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
 private void umbral(){
// Aquí se guarda un valor dentro de una variable.
    AplicacionVista.cabecera("1.6. RECORDATORIO DE RECARGA");Medicamento m=elegir();
    if(m==null){Entrada.pausa(s);return;}
// Aquí se guarda un valor dentro de una variable.
    int u=Entrada.noNegativo(s,"Cantidad mínima/umbral (0 desactiva): ");
    if(Entrada.confirmar(s,"¿Guardar umbral de "+u+" unidades?")){
// Aquí se guarda un valor dentro de una variable.
        m.setUmbral(u);System.out.println("Recordatorio configurado. Se alertará cuando el stock sea <= "+u+".");
    }
    Entrada.pausa(s);
}
}