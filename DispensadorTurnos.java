public class DispensadorTurnos {
    // Atributos privados - Contadores
    private int contadorGeneral;
    private int contadorPreferencial;
    
    // Constructor
    public DispensadorTurnos() {
        this.contadorGeneral = 0;
        this.contadorPreferencial = 0;
    }
    
    // Método principal para generar tickets
    public Turno generarTicket(Persona p, EstadoCliente e) {
        String codigo;
        TipoTurno tipo;
        
        // Lógica: Si es cliente (preferencial) o no (general)
        if (e.validarPrioridad()) {
            // Es cliente preferencial
            contadorPreferencial++;
            codigo = "P-" + contadorPreferencial;
            tipo = TipoTurno.crearPreferencial();
        } else {
            // Es turno general
            contadorGeneral++;
            codigo = "G-" + contadorGeneral;
            tipo = TipoTurno.crearGeneral();
        }
        
        // Crear y retornar el objeto Turno
        return new Turno(codigo, p, tipo);
    }
    
    // Métodos para consultar los contadores
    public int getContadorGeneral() {
        return contadorGeneral;
    }
    
    public int getContadorPreferencial() {
        return contadorPreferencial;
    }
}
