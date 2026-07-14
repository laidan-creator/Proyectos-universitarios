// Archivo comentado: se agregaron explicaciones adicionales sin cambiar la lógica.
package proyecto.util;
import java.time.*;
import java.time.format.*;
import java.util.Scanner;
import java.util.regex.Pattern;

/**
 * Caja de herramientas para leer datos desde consola sin repetir validaciones
 */

// Esta clase reúne datos o funciones relacionadas para una parte del programa.
public final class Entrada {
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
// Aquí se guarda un valor dentro de una variable.
    public static final DateTimeFormatter FECHA=DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
// Aquí se guarda un valor dentro de una variable.
    public static final DateTimeFormatter HORA=DateTimeFormatter.ofPattern("HH:mm");
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
// Aquí se guarda un valor dentro de una variable.
    public static final DateTimeFormatter FECHA_HORA=DateTimeFormatter.ofPattern("dd/MM/uuuu - HH:mm");
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
// Aquí se guarda un valor dentro de una variable.
    private static final Pattern EMAIL=Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$"); private Entrada(){}

// Este método realiza una tarea específica cuando otra parte del programa lo llama.
 public static String texto(Scanner s,String msg){
    while(true){
        System.out.print(msg);
// Aquí se guarda un valor dentro de una variable.
        String v=s.nextLine().trim();
    if(!v.isBlank())return v;
    System.out.println("El valor no puede quedar vacío.");
}
}

// Este método realiza una tarea específica cuando otra parte del programa lo llama.
 public static String emailOpcional(Scanner s,String msg){
    while(true){
        System.out.print(msg);
// Aquí se guarda un valor dentro de una variable.
        String v=s.nextLine().trim();
        if(v.isBlank()||EMAIL.matcher(v).matches())return v;
        System.out.println("Email inválido. Ejemplo: nombre@dominio.com");
    }
}

 // Método central para números de menú. Reintenta hasta recibir algo válido.
 // El catch ignora el detalle del error porque al usuario le importa corregir la entrada,
 // no leer una novela sobre NumberFormatException.
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
 public static int entero(Scanner s,String msg,int min,int max){
    while(true){
        System.out.print(msg);
        try{
// Aquí se guarda un valor dentro de una variable.
            int n=Integer.parseInt(s.nextLine().trim());
// Aquí se guarda un valor dentro de una variable.
            if(n>=min&&n<=max)return n;
        }
        catch(Exception ignored){}
        System.out.println("Ingrese un número entre "+min+" y "+max+".");
    }
}

// Este método realiza una tarea específica cuando otra parte del programa lo llama.
 public static int positivo(Scanner s,String msg){
    return entero(s,msg,1,Integer.MAX_VALUE);
}

// Este método realiza una tarea específica cuando otra parte del programa lo llama.
public static int noNegativo(Scanner s,String msg){
    return entero(s,msg,0,Integer.MAX_VALUE);
}
 
 // ResolverStyle.STRICT hace el trabajo sucio: 31/02 no pasa aunque alguien insista.
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
 public static LocalDate fecha(Scanner s,String msg){
    while(true){
        System.out.print(msg+" (DD/MM/AAAA): ");
        try{
            return LocalDate.parse(s.nextLine().trim(),FECHA);
        }
        catch(Exception e){System.out.println("Fecha inválida. Ejemplo: 28/05/2026");
        }
    }
}
 
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
 public static LocalTime hora(Scanner s,String msg){
    while(true){System.out.print(msg+" (HH:MM, formato 24h): ");
    try{
        return LocalTime.parse(s.nextLine().trim(),HORA);
    }
    catch(Exception e){
        System.out.println("Hora inválida. Ejemplo: 08:30");
    }
}
}
 
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
 public static boolean confirmar(Scanner s,String msg){
    while(true){
        System.out.print(msg+" (S/N): ");
// Aquí se guarda un valor dentro de una variable.
        String v=s.nextLine().trim();
        if(v.equalsIgnoreCase("S"))return true;
        if(v.equalsIgnoreCase("N"))return false;
        System.out.println("Responda S o N.");
    }
}
 
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
 public static void pausa(Scanner s){
    System.out.print("\nPresione ENTER para regresar...");
 s.nextLine();

 }
}