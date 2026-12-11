class PlanBase {
    // Atributos de instancia
    protected int usuarios;
    protected int base;

    // SERVICIOS
    // Constructor
    public PlanBase(int u, int b) {
        if (u >= 0 && b >= 0) {
            usuarios = u;
            base = b;
        }
        else {
            usuarios = 0;
            base = 0;
        }
    }

    // Metodos
    // Consultas
    public int obtenerUsuarios() {
        return usuarios;
    }
    public int obtenerBase() {
        return base;
    }
    public int costoPlan() {
        return ((base * 2) + (usuarios * 10));
    }
}