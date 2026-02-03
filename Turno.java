public class Turno {
    // Atributos
    private String codigo;
    private Persona persona;
    private TipoTurno tipo;
    
    // Constructor
    public Turno(String codigo, Persona persona, TipoTurno tipo) {
        this.codigo = codigo;
        this.persona = persona;
        this.tipo = tipo;
    }
    
    // Método para mostrar información del turno
    public void mostrarInformacion() {
        System.out.println("\n╔═══════════════════════════════════════╗");
        System.out.println("║       TICKET DE TURNO                 ║");
        System.out.println("╠═══════════════════════════════════════╣");
        System.out.println("║ Código: " + codigo + "                         ║");
        System.out.println("║ Tipo: " + tipo.getNombreCategoria() + "                      ║");
        System.out.println("║ Nombre: " + persona.getNombre() + "                   ║");
        System.out.println("║ Teléfono: " + persona.getTelefono() + "              ║");
        System.out.println("╚═══════════════════════════════════════╝\n");
    }
    
    // Getters
    public String getCodigo() {
        return codigo;
    }
    
    public Persona getPersona() {
        return persona;
    }
    
    public TipoTurno getTipo() {
        return tipo;
    }
}
