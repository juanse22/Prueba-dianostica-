public class EstadoCliente {
    // Atributo private
    private boolean esCliente;
    
    // Constructor
    public EstadoCliente(boolean esCliente) {
        this.esCliente = esCliente;
    }
    
    // Método para validar prioridad
    public boolean validarPrioridad() {
        return esCliente;
    }
    
    // Getter
    public boolean isEsCliente() {
        return esCliente;
    }
    
    // Setter
    public void setEsCliente(boolean esCliente) {
        this.esCliente = esCliente;
    }
}
