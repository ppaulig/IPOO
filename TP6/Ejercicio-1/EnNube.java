class EnNube extends PlanBase {
    // Atributos de instancia
    protected int espacio;

    // SERVICIOS
    // Constructor
    public EnNube(int u, int b, int e) {
        super(u, b);
        if (e >= 0) espacio = e;
        else espacio = 0;
    }

    // Metodos
    // Consultas
    public int obtenerEspacio() {
        return espacio;
    }
    public int costoPlan(int p) { // sobrecarga
        return ((espacio * p) + base + usuarios);
    }
}