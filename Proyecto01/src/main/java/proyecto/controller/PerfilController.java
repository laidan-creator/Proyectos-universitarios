// Archivo comentado: se agregaron explicaciones adicionales sin cambiar la lógica.
package proyecto.controller;
import proyecto.modelo.Perfil;
import java.util.ArrayList;
import java.util.List;

/**
 * Controlador responsable de crear y listar perfiles
 *
 * Mantiene la colección principal de perfiles y evita que la vista administre directamente esa lista
 * Controlador pequeño pero cumple su trabajo
 */

// Esta clase reúne datos o funciones relacionadas para una parte del programa.
public class PerfilController {
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
// Aquí se guarda un valor dentro de una variable.
    private final List<Perfil> perfiles=new ArrayList<>();
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
    public List<Perfil> listar(){
        return List.copyOf(perfiles);
    }

// Este método realiza una tarea específica cuando otra parte del programa lo llama.
// Aquí se guarda un valor dentro de una variable.
    public Perfil crear(String n,String r,String e){Perfil p=new Perfil(n,r,e);perfiles.add(p);
        return p;
    }
}