class Rubrica {
    // Atributos de instancia
    protected int legajo;
    protected int comunicacion;
    protected int autonomia;
    protected int responsabilidad;

    // SERVICIOS
    // Constructor
    public Rubrica(int l, int c, int a, int r) {
        if (l >= 0) legajo = l;
        else legajo = 0;
        if (c >= 0) comunicacion = c;
        else comunicacion = 0;
        if (a >= 0) autonomia = a;
        else autonomia = 0;
        if (r >= 0) responsabilidad = r;
        else responsabilidad = 0;
    }

    // Metodos
    // Comandos
    public void establecerComunicacion(int p) {
        if (p >= 0) comunicacion = p;
    }
    public void establecerAutonomia(int p) {
        if (p >= 0) autonomia = p;
    }
    public void establecerResponsabilidad(int p) {
        if (p >= 0) responsabilidad = p;
    }
    // Consultas
    public int obtenerLegajo() {
        return legajo;
    }
    public int obtenerComunicacion() {
        return comunicacion;
    }
    public int obtenerAutonomia() {
        return autonomia;
    }
    public int obtenerResponsabilidad() {
        return responsabilidad;
    }
    public String toString() {
        return "Legajo: " + legajo + ", Comunicacion: " + comunicacion + ", Autonomia: " + autonomia + ", Responsabilidad: " + responsabilidad;
    }
    public int total() {
        return (comunicacion + autonomia + responsabilidad);
    }
    public double promedio() {
        return ((comunicacion + autonomia + responsabilidad) / 3.0);
    }
    public double productividad() {
        return ((2 * comunicacion) + (3 * autonomia) + (5 * responsabilidad));
    }
}