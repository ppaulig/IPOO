class PolizaEscolar extends Poliza {
    // Atributos de instancia
    protected int cantAlumnos;
    protected int cantDocentes;

    // SERVICIOS
    // Constructor
    public PolizaEscolar(int np) {
        super(np); // Si necesito que np sea positivo como valido? porque debo usar super en la primer linea si o si
        // Paso el requiere del padre aca tambien?
    }
    public PolizaEscolar(int np, int i, int r, int ca, int cd) {
        super(np,i,r); // Paso el requiere del padre aca tambien?
        if (ca >= 0) cantAlumnos = ca;
        else cantAlumnos = 0;
        if(cd >= 0) cantDocentes = cd;
        else cantDocentes = 0;
    }

    // Metodos
    // Comandos
    public void establecerCantAlumnos(int n) {
        if (n >= 0) cantAlumnos = n;
    }
    public void establecerCantDocentes(int n) {
        if (n >= 0) cantDocentes = n;
    } 
    // Consultas
    public int obtenerCantAlumnos() {
        return cantAlumnos;
    }
    public int obtenerCantDocentes() {
        return cantDocentes;
    }
    public double obtenerCostoPoliza(int p) { // sobrecarga
        double costo = -1;
        if (p >= 0) {
            costo = (obtenerCostoPoliza() + (cantAlumnos * p * 1.5) + (cantDocentes * p));
        }
        return costo;
    }

}