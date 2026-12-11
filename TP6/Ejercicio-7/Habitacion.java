class Habitacion extends Alojamiento{
    // Atributos de instancia
    protected int camas;

    // SERVICIOS
    // Constrcutor
    public Habitacion(int id, int p, int c) {
        super(id, p);
        if (c >= 0) camas = c;
        else camas = 0;
    }

    // Metodos
    // Consultas
    public int obtenerCamas() {
        return camas;
    }
    public double costoDiario(int p) {
        double costo = -1;
        if (p >= 0) costo = camas * (p / 2);
        return costo;
    }
}