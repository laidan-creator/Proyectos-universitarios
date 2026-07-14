// Archivo comentado: se agregaron explicaciones adicionales sin cambiar la lógica.
package proyecto.vista;
import proyecto.controller.*; 
import proyecto.modelo.*; 
import proyecto.util.Entrada; 
import java.time.*; 
import java.util.*;

/**
 * Vista principal de la aplicación
 *
 * Aquí está la navegación general: perfiles, menú principal y carga de datos iniciales
 * Es una clase grande porque coordina el arranque; si llega a crecer mucho más, haganla en dos partes
 */

// Esta clase reúne datos o funciones relacionadas para una parte del programa.
public class AplicacionVista { 
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
// Aquí se guarda un valor dentro de una variable.
    private final Scanner scanner=new Scanner(System.in); 
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
// Aquí se guarda un valor dentro de una variable.
    private final PerfilController perfiles=new PerfilController(); 
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
    public AplicacionVista(){cargarDatosIniciales();
    }

 // Datos mínimos obligatorios para que el programa no arranque como un desierto.
 // Se cargan una sola vez al construir la vista principal.
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
 private void cargarDatosIniciales(){
// Aquí se guarda un valor dentro de una variable.
    Perfil p=perfiles.crear("Daniel Noboa","Usuario principal","daniel@ejemplo.com"); 
// Aquí se guarda un valor dentro de una variable.
    SaludController c=new SaludController(p);
    c.agregarMedicamento(new Medicamento("Paracetamol",30,"Pastilla","Cada día",List.of(),List.of("08:00"),"1 pastilla"));
// Aquí se guarda un valor dentro de una variable.
    Medico m=new Medico("Dr. Carlos Mendoza","Medicina general","+593 98 765 4321","carlos@medico.ec","Quito");
    c.agregarMedico(m);
    c.agregarCita(new Cita("Control general",m,LocalDateTime.now().plusDays(7).withSecond(0).withNano(0)));
    c.agregarActividad(new ActividadFisica(LocalDate.now().minusDays(1),"Caminar",30,"Mañana"));
    c.agregarNota(new NotaSalud("Me siento bien hoy.",LocalDateTime.now().minusHours(2)));
}
 
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
 public void iniciar(){
    while(true){
        cabecera("PERFILES DISPONIBLES");
        perfiles.listar().forEach(p->System.out.println(p.descripcion()));
        System.out.println("\n[1] Crear perfil\n[2] Seleccionar perfil\n[3] Salir");
// Aquí se guarda un valor dentro de una variable.
        int op=Entrada.entero(scanner,"> Seleccione una opción: ",1,3);
        if(op==1)crearPerfil();else if(op==2)seleccionarPerfil();
        else {System.out.println("Hasta luego.");return;
            }
        }
    }
 
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
private void crearPerfil() {
    cabecera("CREAR PERFIL");

    // Validar nombre
    String n;

    do {
        n = Entrada.texto(scanner, "Nombre del usuario: ");

        if (!n.matches("[a-zA-ZÁÉÍÓÚáéíóúÑñ ]+")) {
            System.out.println("Error: El nombre solo puede contener letras.");
        }

    } while (!n.matches("[a-zA-ZÁÉÍÓÚáéíóúÑñ ]+"));

    // Seleccionar relación
    String[] relaciones = {
        "Usuario principal",
        "Padre",
        "Madre",
        "Hijo",
        "Hija",
        "Cónyuge",
        "Hermano",
        "Hermana"
    };

    System.out.println("\nTipo de relación:");

    for (int i = 0; i < relaciones.length; i++) {
        System.out.println((i + 1) + ". " + relaciones[i]);
    }

    int opcion = Entrada.entero(
            scanner,
            "Seleccione una opción: ",
            1,
            relaciones.length
    );

    String r = relaciones[opcion - 1];

    // Email
    String e = Entrada.emailOpcional(scanner, "Email (opcional): ");

    // Crear perfil
    Perfil p = perfiles.crear(n, r, e);

    System.out.println("\nPerfil creado correctamente.");
    System.out.println("Código: " + p.getCodigo());
    System.out.println("Nombre: " + p.getNombre());
    System.out.println("Relación: " + p.getRelacion());

    Entrada.pausa(scanner);
}
 
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
 private void seleccionarPerfil(){
// Aquí se guarda un valor dentro de una variable.
    List<Perfil> lista=perfiles.listar();
    if(lista.isEmpty()){
        System.out.println("No existen perfiles.");
        return;
    }
// Aquí se guarda un valor dentro de una variable.
    for(int i=0;i<lista.size();i++)System.out.println("["+(i+1)+"] "+lista.get(i).descripcion());
// Aquí se guarda un valor dentro de una variable.
    int n=Entrada.entero(scanner,"> Seleccione el perfil: ",1,lista.size());menuPerfil(lista.get(n-1));
}
 
 // OJO: este controlador trabaja sobre el mismo objeto Perfil seleccionado.
 // Por eso los cambios sobreviven al entrar y salir de los submenús.
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
 private void menuPerfil(Perfil p){
// Aquí se guarda un valor dentro de una variable.
    SaludController c=new SaludController(p);
    while(true){cabecera("MENÚ PRINCIPAL - "+p.getNombre());
    System.out.println("[1] Administrar medicamentos\n[2] Administrar médicos\n[3] Administrar citas médicas\n[4] Administrar actividad física\n[5] Administrar notas de salud\n[6] Regresar a perfiles");
// Aquí se guarda un valor dentro de una variable.
    int op=Entrada.entero(scanner,"> Seleccione: ",1,6);
    switch(op){case 1->new MedicamentoVista(c,scanner).mostrar();
        case 2->new MedicoVista(c,scanner).mostrar();
        case 3->new CitaVista(c,scanner).mostrar();
        case 4->new ActividadVista(c,scanner).mostrar();
        case 5->new NotaVista(c,scanner).mostrar();
        default->{return;

        }
    }
}
}
 
// Este método realiza una tarea específica cuando otra parte del programa lo llama.
 public static void cabecera(String titulo){
    System.out.println("\n=========================\n SISTEMA DE CONTROL DE MEDICAMENTOS (Versión 1.0)\n=========================\n["+titulo+"]");
}

}
