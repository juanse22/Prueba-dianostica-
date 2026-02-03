import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Crear el scanner para leer entrada del teclado
        Scanner sc = new Scanner(System.in);
        
        // Crear el dispensador de turnos
        DispensadorTurnos dispensador = new DispensadorTurnos();
        
        boolean salir = false;
        
        System.out.println("╔════════════════════════════════════════════╗");
        System.out.println("║  SISTEMA DE DISPENSADOR DE TURNOS          ║");
        System.out.println("╚════════════════════════════════════════════╝\n");
        
        // Ciclo principal
        do {
            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("1. Generar turno");
            System.out.println("2. Ver estadísticas");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");
            
            String opcion = sc.nextLine();
            
            switch (opcion) {
                case "1":
                    // Generar un nuevo turno
                    System.out.print("\nIngrese el nombre: ");
                    String nombre = sc.nextLine();
                    
                    System.out.print("Ingrese el teléfono: ");
                    String telefono = sc.nextLine();
                    
                    System.out.print("¿Es cliente preferencial? (s/n): ");
                    String respuesta = sc.nextLine();
                    
                    // Crear la persona
                    Persona persona = new Persona(nombre, telefono);
                    
                    // Crear el estado del cliente
                    boolean esCliente = respuesta.equalsIgnoreCase("s") || respuesta.equalsIgnoreCase("si");
                    EstadoCliente estado = new EstadoCliente(esCliente);
                    
                    // Generar el turno
                    Turno turno = dispensador.generarTicket(persona, estado);
                    
                    // Mostrar el ticket
                    turno.mostrarInformacion();
                    break;
                    
                case "2":
                    // Mostrar estadísticas
                    System.out.println("\n╔═══════════════════════════════════════╗");
                    System.out.println("║       ESTADÍSTICAS DEL DÍA            ║");
                    System.out.println("╠═══════════════════════════════════════╣");
                    System.out.println("║ Turnos Generales: " + dispensador.getContadorGeneral() + "               ║");
                    System.out.println("║ Turnos Preferenciales: " + dispensador.getContadorPreferencial() + "         ║");
                    System.out.println("║ Total: " + (dispensador.getContadorGeneral() + dispensador.getContadorPreferencial()) + "                          ║");
                    System.out.println("╚═══════════════════════════════════════╝\n");
                    break;
                    
                case "3":
                    // Salir del sistema
                    System.out.println("\n¡Gracias por usar el sistema!");
                    System.out.println("Hasta pronto.\n");
                    salir = true;
                    break;
                    
                default:
                    System.out.println("\n⚠ Opción no válida. Por favor intente de nuevo.");
                    break;
            }
            
        } while (!salir);
        
        // Cerrar el scanner
        sc.close();
    }
}
