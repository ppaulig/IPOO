class NominaEmpleados extends Coleccion {
    // SERVICIOS
    // Constructor
    public NominaEmpleados(int n) {
        super(n);
    }

    // Metodos
    // Consultas
    public int contarSupHoras(int h) {
        int contador = 0;
        if (h >= 0) {
            for (int i = 0; i < cant; i++) {
                if (((Empleado) recuperarElemento(i)).obtenerCantHoras() > h) contador++;
            }
        }
        return contador;
    }
    public double sumarSueldos() {
        double suma = 0;
        for (int i = 0; i < cant; i++) {
            suma += ((Empleado) recuperarElemento(i)).obtenerSueldo();
        }
        return suma;
    }
}