// Archivo comentado: se agregaron explicaciones adicionales sin cambiar la lógica.
package proyecto.modelo;


//Abstracción común para objetos seleccionables mediante un código secuencial

public abstract class EntidadConCodigo {
    private final String codigo;
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
// Aquí se guarda un valor dentro de una variable.
    protected EntidadConCodigo(String codigo) { this.codigo = codigo;
    }
    
    /** @return código único de la entidad */

// Este método realiza una tarea específica cuando otra parte del programa lo llama.
    public String getCodigo() {return codigo;}

    /** @return texto descriptivo polimórfico */
    
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
    public abstract String descripcion();
}