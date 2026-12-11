class Tecnico extends Empleado {
    public Tecnico(int leg, String nombre, int canth, double valorh) {
        super(leg, nombre, canth, valorh);
    }
    public double obtenerSueldo() {
        return super.obtenerSueldo() + (0.15 * super.obtenerSueldo());
    }
}