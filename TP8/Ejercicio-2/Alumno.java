class Alumno extends Elemento {
    // Atributos de instancia
    private int nroIngreso;
    private String nombre;
    private double promedio;

    // SERVICIOS
    // Constructor
    public Alumno(int i, String n, double p) {
        nroIngreso = i;
        nombre = n;
        promedio = p;  
    }

    // Metodos
    // Consultas
    public int obtenerNroIngreso() {
        return nroIngreso;
    }
    public String obtenerNombre() {
        return nombre;
    }
    public double obtenerPromedio() {
        return promedio;
    }
    public boolean esEquivalente(Elemento e) {
        boolean equivalentes;
        if (e == this) equivalentes = true;
        else {
            if (e == null) equivalentes = false;
            else {
                if (this.getClass() != e.getClass()) equivalentes = false;
                else {
                    Alumno casting = (Alumno) e;
                    equivalentes = nroIngreso == casting.obtenerNroIngreso() && nombre == casting.obtenerNombre() && promedio == casting.obtenerPromedio();
                }
            }
        }
        return equivalentes;
    }
    public boolean esMayor(Elemento e) {
        // Requiere que e sea de clase Alumno
        return nroIngreso > ((Alumno) e).obtenerNroIngreso();
    }
    public String toString() {
        return "{ NroIngreso: " + nroIngreso + ", Nombre: " + nombre + ", Promedio: " + promedio + " }";
    }
}