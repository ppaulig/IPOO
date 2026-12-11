class Vehiculo {
    // Atributos de instancia
    private Hora ingreso, egreso;
    private int numero;
    private String patente;

    // SERVICIOS
    // Constructor
    public Vehiculo(Hora i, int n, String p){
        numero = n;
        patente = p;
        egreso = null;
        if (i != null) ingreso = i;
        else ingreso = new Hora(7, 0);
    }

    // Metodos
    // Comandos
    public void egresaVehiculo(Hora c) {
        egreso = c;
    }
    public void copy(Vehiculo v) {
        // Requiere v ligado y ya egresado
        ingreso.copy(v.obtenerIngreso());
        egreso.copy(v.obtenerEgreso());
        numero = v.obtenerNumero();
        patente = v.obtenerPatente();
    }
    // Consultas
    public Hora obtenerIngreso() {
        return ingreso;
    }
    public Hora obtenerEgreso() {
        return egreso;
    }
    public int obtenerNumero() {
        return numero;
    }
    public String obtenerPatente() {
        return patente;
    }
    public int obteneraCobrar(Tarifa t) {
        int cobrar = 0;

        if (egreso != null) {
            int tiempo = egreso.diferenciaMinutos(ingreso);
            if (tiempo > 60) cobrar = t.obtenerTFija();
            else {
                if (tiempo > 30) cobrar = t.obtenerT60();
                else {
                    if (tiempo > 15) cobrar = t.obtenerT30();
                    else cobrar = t.obtenerT15();
                }
            }
        }
        return cobrar;
    }
    public boolean anterior(Vehiculo v) {
        // Requiere v ligado
        return ingreso.anterior(v.obtenerIngreso());
    }
    public boolean equals(Vehiculo c) {
        // Requiere v ligado
        return (ingreso.equals(c.obtenerIngreso())) && (egreso.equals(c.obtenerEgreso())) && (numero == c.obtenerNumero()) && (patente == c.obtenerPatente());
    }
    public String toString() {
        String egresoStr = (egreso != null) ? egreso.toString() : "Sin egreso";
        return "{ Ingreso: " + ingreso.toString() + ", Egreso: " + egresoStr + ", Numero: " + numero + ", Patente: " + patente + " }";
    }
}