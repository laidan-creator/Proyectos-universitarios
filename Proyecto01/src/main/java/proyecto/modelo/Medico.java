// Archivo comentado: se agregaron explicaciones adicionales sin cambiar la lógica.
package proyecto.modelo;

/**
 * Modelo de un médico registrado dentro de un perfil
 * 
 * Conserva los datos de contacto necesarios para mostrarlo y asociarlo con citas
 */

// Esta clase reúne datos o funciones relacionadas para una parte del programa.
public class Medico extends EntidadConCodigo {
// Aquí se guarda un valor dentro de una variable.
    private static int secuencia=1; 
    private String nombre,especialidad,telefono,email,direccion;
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
    public Medico(String n,String e,String t,String em,String d){
        super(String.format("M-%02d",secuencia++));
// Aquí se guarda un valor dentro de una variable.
        nombre=n;especialidad=e;telefono=t;email=em;direccion=d;
    }
    
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
    public String getNombre(){return nombre;}
    
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
// Aquí se guarda un valor dentro de una variable.
    public void setNombre(String v){nombre=v;}
    
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
    public String getEspecialidad(){return especialidad;}

// Este método realiza una tarea específica cuando otra parte del programa lo llama.
// Aquí se guarda un valor dentro de una variable.
    public void setEspecialidad(String v){especialidad=v;}

// Este método realiza una tarea específica cuando otra parte del programa lo llama.
    public String getTelefono(){return telefono;}

// Este método realiza una tarea específica cuando otra parte del programa lo llama.
// Aquí se guarda un valor dentro de una variable.
    public void setTelefono(String v){telefono=v;}
    
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
    public String getEmail(){return email;}
    
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
// Aquí se guarda un valor dentro de una variable.
    public void setEmail(String v){email=v;}
    
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
    public String getDireccion(){return direccion;}
    
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
// Aquí se guarda un valor dentro de una variable.
    public void setDireccion(String v){direccion=v;}
    
    @Override
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
    public String descripcion(){
        return getCodigo()+" | "+nombre+" | "+especialidad+" | "+telefono;
    }
}