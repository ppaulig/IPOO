class RubricaLider extends Rubrica{
    // Atributos de instancia
    protected int gestionConflictos;
    protected int gestionCambios;

    // SERVICIOS
    // Constructor
    public RubricaLider(int l, int c, int a, int r, int go, int ga) {
        super(l, c, a, r);
        if (go >= 0) gestionConflictos = go;
        else gestionConflictos = 0;
        if (ga >= 0) gestionCambios = ga;
        else gestionCambios = 0;
    }

    // Metodos
    // Comandos
    public void establecerConflictos(int p) {
        if (p >= 0) gestionConflictos = p;
    }
    public void establecerCambios(int p) {
        if (p >= 0) gestionCambios = p;
    }
    // Consultas
    public int obtenerConflictos() {
        return gestionConflictos;
    }
    public int obtenerCambios() {
        return gestionCambios;
    }
    public String toString() { // redefinicion
        return super.toString() + ", Gestion conflictos: " + gestionConflictos + ", Gestion cambios: " + gestionCambios;
    }
    public int total() { // redefinicion
        return (comunicacion + responsabilidad + autonomia + gestionCambios + gestionConflictos);
    }
    public double promedio() {
       return ((comunicacion + responsabilidad + autonomia + gestionCambios + gestionConflictos) / 5.0); 
    }
}