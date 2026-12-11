class Departamento extends Alojamiento {
    // Atributos de instancia
    protected int ambientes;
    protected boolean balcon;

    // SERVICIOS
    // Constrcutor
    public Departamento(int id, int p, int a, boolean b) {
        super(id, p);
        if (a >= 0) ambientes = a;
        else ambientes = 0;
        balcon = b;
    }
    
    //Metodos
    // Consultas
    public boolean tieneBalcon() {
        return balcon;
    }
    public int obtenerAmbientes() {
        return ambientes;
    }
    public double costoDiario(int p) {
        double costo = -1;
        if (p >= 0) {
            costo = ambientes * p;
            if (balcon) costo += 150;
        }
        return costo;
    }
}