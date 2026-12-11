class PromocionPymes extends PlanBase {
    // Atributos de instancia
    protected boolean activa;

    // SERVICIOS
    // Constructor
    public PromocionPymes(int u, int b) {
        super(u,b);
        activa = true;
    }

    // Metodos
    // Comandos
    public void cambiarActiva() {
        activa = !activa;
    }
    // Consultas
    public boolean estaActiva() {
        return activa;
    }
    public int costoPlan() {  // redefinicion
        int costo;
        if (activa) costo = base;
        else costo = base + (usuarios * 5);
        return costo;
    }
}