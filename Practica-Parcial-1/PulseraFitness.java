class PulseraFitness {
    // Atributos de clase
    private static final int minPasos = 10000;

    // Atributos de instancia
    private int [] registro;

    // SERVICIOS
    // Constructor
    public PulseraFitness(int n) {
        // Requiere n > 0
        registro = new int [n];
    }

    // Metodos
    // Comandos
    public void establecerCantPasos(int d, int pasos) {
        if ( (d >= 0 && d < registro.length) && pasos >= 0) {
            registro[d] = pasos;
        }
    }
    // Consultas
    public int obtenerCantDias() {
        return registro.length;
    }
    public int obtenerCantPasos(int d) {
        int pasos = -1;
        if (d >= 0 && d < registro.length) pasos = registro[d];
        return pasos;
    }
    public boolean alMenosNDiasCumplidos(int n) {
        // Requiere n > 0
        boolean alMenosN = false;
        if (n <= registro.length) {
            int contador = 0;
            for(int i = 0; !alMenosN && i < registro.length; i++) {
                if (registro[i] >= minPasos) contador++;
                if (contador >= n) alMenosN = true;
            }
        }
        return alMenosN;
    }
    public int diaMasActivo() {
        int dia = -1;
        int mayorPasos = -1;
        for (int i = 0; i < registro.length; i++) {
            if (registro[i] > mayorPasos) {
                dia = i;
                mayorPasos = registro[i];
            }
        }
        return dia;
    }


}
