class Empleado extends Elemento {
    // Atributos de instancia
    private int legajo;
    private String nombre;
    private int cantHoras;
    private double valorHora;

    // SERVICIOS
    // Constructor
    public Empleado(int leg, String nombre, int canth, double valorh) {
        legajo = leg;
        this.nombre = nombre;
        cantHoras = canth;
        valorHora = valorh;
    }

    // Metodos
    // Consultas
    public int obtenerLegajo() {
        return legajo;
    }
    public double obtenerSueldo() {
        return cantHoras * valorHora;
    }
    public int obtenerCantHoras() {
        return cantHoras;
    }
    public String obtenerNombre() {
        return nombre;
    }
    public boolean esEquivalente(Elemento e) {
        // Requiere que e sea de clase Empleado;
        return e != null && legajo == ((Empleado) e).obtenerLegajo();    
    }
    public boolean esMayor(Elemento e) {
        // Requiere que e sea de clase Empleado
        return e != null && legajo > ((Empleado) e).obtenerLegajo();
    }
}