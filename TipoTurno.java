public class TipoTurno {
    // Atributos
    private String nombreCategoria;
    private String prefijo;
    
    // Constructor
    public TipoTurno(String nombreCategoria, String prefijo) {
        this.nombreCategoria = nombreCategoria;
        this.prefijo = prefijo;
    }
    
    // Métodos estáticos para obtener tipos predefinidos
    public static TipoTurno crearGeneral() {
        return new TipoTurno("General", "G");
    }
    
    public static TipoTurno crearPreferencial() {
        return new TipoTurno("Preferencial", "P");
    }
    
    // Getters
    public String getNombreCategoria() {
        return nombreCategoria;
    }
    
    public String getPrefijo() {
        return prefijo;
    }
    
    // Setters
    public void setNombreCategoria(String nombreCategoria) {
        this.nombreCategoria = nombreCategoria;
    }
    
    public void setPrefijo(String prefijo) {
        this.prefijo = prefijo;
    }
}
