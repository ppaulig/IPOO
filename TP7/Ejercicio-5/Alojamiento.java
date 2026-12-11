abstract class Alojamiento {
    // Atributos de instancia
    protected int id;
    protected int personas;

    // SERVICIOS
    // Constructor
    public Alojamiento(int id, int p) {
        if (id >= 0) this.id = id;
        else this.id = 0;
        if (p >= 0) personas = p;
        else personas = 0;
    }

    // Metodos
    // Consultas
    public int obtenerId() {
        return id;
    }
    public int obtenerPersonas() {
        return personas;
    }
    public String toString() {
        return "Id: " + id + ", Personas: " + personas;
    }
    public abstract double costoDiario(int p);

}