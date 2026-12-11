class Criatura extends Elemento {
    // Atributos de clase
    private static final int maxEnergia = 1000;
    // Atributos de instancia
    private String nombre;
    private int energia;

    // SERVICIOS
    // Constructor
    public Criatura(String nom) {
        // Requiere nom ligado
        nombre = nom;
        energia = maxEnergia;
    }
    
    // Metodos
    // Comandos
    public void jugar() {
        if (energia > 0) energia--;
    }
    // Consultas
    public String obtenerNombre() {
        return nombre;
    }
    public int obtenerEnergia() {
        return energia;
    }
    public boolean equals(Elemento c) {
        return c != null && c.getClass() == this.getClass() && ((Criatura) c).obtenerEnergia() == energia && ((Criatura) c).obtenerNombre() == nombre;
    }
    public boolean complemento(Elemento c){
       return (energia + ((Criatura) c).obtenerEnergia()) > maxEnergia; 
    }

}