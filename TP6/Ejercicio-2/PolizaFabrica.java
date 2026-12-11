class PolizaFabrica extends Poliza {
    // Atributos de instancia
    protected int cantOperarios;
    protected float valorEquipo;

    // SERVICIOS
    // Constructor
    public PolizaFabrica(int np) {
        // Requiere np positivo
        super(np);
    }
    public PolizaFabrica(int np, float i, float r, int co, float ve) {
        // Requiere np, i y r positivos
        super(np, i, r);
        if (co >= 0) cantOperarios = co;
        else cantOperarios = 0;
        if (ve >= 0) valorEquipo = ve;
        else valorEquipo = 0;
    }

    // Metodos
    // Comandos
    public void establecerCantOperarios(int n) {
        if (n >= 0) cantOperarios = n;
    }
    public void establecerValorEquipo(int n) {
        if (n >= 0) valorEquipo = n;
    }
    // Consultas
    public int obtenerCantOperarios() {
        return cantOperarios;
    }
    public float obtenerValorEquipos() {
        return valorEquipo;
    }
    public double obtenerCostoPoliza() { // redefinicion
        return (obtenerCostoPoliza() + (cantOperarios * 500) + (valorEquipo * 0.8));
    }
}