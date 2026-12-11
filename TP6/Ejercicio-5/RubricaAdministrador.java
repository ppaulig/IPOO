class RubricaAdministrador extends RubricaLider {
    // Atributos de instancia
    protected int proyectos;

    // SERVICIOS
    // Constructor
    public RubricaAdministrador(int l, int c, int a, int r, int go, int ga, int p) {
        super(l, c, a, r, go, ga);
        if (p >= 0) proyectos = p;
        else proyectos = 0;
    }

    // Metodos
    public void aumentarProyectos() {
        proyectos++;
    }   

    // Consultas
    public int obtenerProyectos() {
        return proyectos;
    }
    public String toString() {
        return super.toString() + ", Proyectos: " + proyectos;
    }
    public double productividad() { // redefinicion
        return ((promedio() * 4) + (proyectos * 10));
    }
}
