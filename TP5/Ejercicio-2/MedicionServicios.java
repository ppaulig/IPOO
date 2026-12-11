class MedicionServicios {
    // Atributos de instancia
    private int gas, agua, electricidad;

    // SERVICIOS
    // Constructor
    public MedicionServicios(int g, int a, int e) {
        if (g >= 0) gas = g;
        if (a >= 0) agua = a;
        if (e >= 0) electricidad = e; 
    }

    // Metodos
    // Comandos
    public void establecerGas(int g) {
        if (g >= 0) gas = g;
    }
    public void establecerAgua(int a) {
        if (a >= 0) agua = a;
    }
    public void establecerElectricidad(int e) {
        if (e >= 0) electricidad = e;
    }
    // Consultas
    public int obtenerGas() {
        return gas;
    }
    public int obtenerAgua() {
        return agua;
    }
    public int obtenerElectricidad() {
        return electricidad;
    }
    public double costoServicios() {
        return (gas * 1.5) + (agua * 0.5) + (electricidad * 2);
    }
    public String toString() {
        return "{ Gas: " + gas + ", Agua: " + agua + ", Electricidad: " + electricidad + " }";
    }


}

