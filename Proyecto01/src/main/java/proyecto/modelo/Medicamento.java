// Archivo comentado: se agregaron explicaciones adicionales sin cambiar la lógica.
package proyecto.modelo;
import java.util.ArrayList;
import java.util.List;

/**
 * Modelo de un medicamento
 *
 * Además de los datos básicos, conserva horarios, tomas, recargas y el umbral de alerta
 * En otras palabras: esta clase carga demasiado, pero todo pertenece al mismo concepto
 */

// Esta clase reúne datos o funciones relacionadas para una parte del programa.
public class Medicamento extends EntidadConCodigo {
// Aquí se guarda un valor dentro de una variable.
 private static int secuencia=1;
 private String nombre,presentacion,frecuencia,dosis; private int stock,umbral;
 private final List<String> dias;
 private final List<String> horarios;
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
// Aquí se guarda un valor dentro de una variable.
 private final List<RegistroToma> tomas=new ArrayList<>();
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
// Aquí se guarda un valor dentro de una variable.
 private final List<Recarga> recargas=new ArrayList<>();

// Este método realiza una tarea específica cuando otra parte del programa lo llama.
 public Medicamento(String n,int s,String p,String f,List<String>d,List<String>h,String dosis){
    super(String.format("MED-%03d",secuencia++));
// Aquí se guarda un valor dentro de una variable.
    nombre=n;stock=s;presentacion=p;frecuencia=f;
// Aquí se guarda un valor dentro de una variable.
    dias=new ArrayList<>(d);
// Aquí se guarda un valor dentro de una variable.
    horarios=new ArrayList<>(h);
// Aquí se guarda un valor dentro de una variable.
    this.dosis=dosis;
}

// Este método realiza una tarea específica cuando otra parte del programa lo llama.
public String getNombre(){return nombre;}

// Este método realiza una tarea específica cuando otra parte del programa lo llama.
// Aquí se guarda un valor dentro de una variable.
public void setNombre(String v){nombre=v;}

// Este método realiza una tarea específica cuando otra parte del programa lo llama.
public String getPresentacion(){return presentacion;}

// Este método realiza una tarea específica cuando otra parte del programa lo llama.
// Aquí se guarda un valor dentro de una variable.
public void setPresentacion(String v){presentacion=v;}

// Este método realiza una tarea específica cuando otra parte del programa lo llama.
public String getFrecuencia(){return frecuencia;}

// Este método realiza una tarea específica cuando otra parte del programa lo llama.
// Aquí se guarda un valor dentro de una variable.
public void setFrecuencia(String v){frecuencia=v;}

// Este método realiza una tarea específica cuando otra parte del programa lo llama.
public String getDosis(){return dosis;}

// Este método realiza una tarea específica cuando otra parte del programa lo llama.
// Aquí se guarda un valor dentro de una variable.
public void setDosis(String v){dosis=v;}

// Este método realiza una tarea específica cuando otra parte del programa lo llama.
public int getStock(){return stock;}

// Este método realiza una tarea específica cuando otra parte del programa lo llama.
public int getUmbral(){return umbral;}

// Este método realiza una tarea específica cuando otra parte del programa lo llama.
public void setUmbral(int v){
// Aquí se guarda un valor dentro de una variable.
    umbral=Math.max(0,v);
}

// Este método realiza una tarea específica cuando otra parte del programa lo llama.
public List<String> getDias(){
    return List.copyOf(dias);
}

// Este método realiza una tarea específica cuando otra parte del programa lo llama.
public List<String> getHorarios(){
    return List.copyOf(horarios);
}

// Este método realiza una tarea específica cuando otra parte del programa lo llama.
public List<RegistroToma> getTomas(){
    return List.copyOf(tomas);
}

// Este método realiza una tarea específica cuando otra parte del programa lo llama.
public List<Recarga> getRecargas(){
    return List.copyOf(recargas);
}

// Registrar una toma también consume inventario.
// Si no queda stock, no inventamos pastillas de la nada. Todavía no llegamos a ese DLC.
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
public boolean registrarToma(RegistroToma t){
// Aquí se guarda un valor dentro de una variable.
    if(stock<=0)return false;
    tomas.add(t);
    stock--;
    return true;
}

// La recarga actualiza el stock y, además, deja evidencia en el historial.
// Si solo sumáramos al stock, después nadie sabría de dónde salieron esas unidades mágicas.
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
public void recargar(int c){
// Aquí se guarda un valor dentro de una variable.
    if(c<=0)throw new IllegalArgumentException("Cantidad inválida");
// Aquí se guarda un valor dentro de una variable.
    stock+=c;
    recargas.add(new Recarga(c));
}

// El valor 0 significa "alerta desactivada".
// Esta condición parece pequeña, pero evita mostrar ALERTA para todo medicamento con stock 0.
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
public boolean tieneAlerta(){
// Aquí se guarda un valor dentro de una variable.
    return umbral>0&&stock<=umbral;
}


@Override
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
public String descripcion(){
    return getCodigo()+" | "+nombre+" | "+presentacion+" | "+frecuencia+" | "+stock+" unidades";
}
}