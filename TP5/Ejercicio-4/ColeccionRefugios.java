class ColeccionRefugios {
    // Atributos de instancia
    private Refugio [] col;
    private int cant; // indica las referencias ligadas / el primer indice disponible

    // SERVICIOS
    // Constructor
    public ColeccionRefugios(int n) {
        // Requiere n > 0
        col = new Refugio[n];
        cant = 0; // no hay referencias ligadas, la primer posicion disponible es 0.
    }

    // Metodos
    // Comandos
    public void insertarRefugio(Refugio r) {
        // Requiere r ligada
        if (cant < col.length) {
            col[cant] = r;
            cant++;
        }
    }
    public void eliminarEscasaSupervivencia() {
        int j = 0;
        for (int i = 0; i < cant; i++) {
            if (col[i].diasSupervivencia() > 1) {
                col[j] = col[i];
                if (i != j) col[i] =  null;
                j++;
            }
            else {
                col[i] = null;
            }
        }
        cant = j;
    }
    // Consultas
    public int tamanoColeccion() {
        return col.length;
    }
    public int cantRefugios() {
        return cant;
    }
    public boolean estaLlena() {
        return (cant == col.length);
    }
    public Refugio obtenerRefugio(int pos) {
        Refugio refugio = null;
        if (pos >= 0 && pos < cant) refugio = col[pos];
        return refugio;
    }
    public boolean hayNSeguidosHabitables(int n) {
        int contador = 0;
        if (n <= cant) {
            for (int i = 0; (contador < n) && (i < cant); i++) {
                if (col[i].esHabitable()) contador++;
                else contador = 0;
            }
        }
        return (contador >= n);
    }
    public boolean equals(ColeccionRefugios c) {
        boolean resultado = false;
        if ((c != null) && (c.tamanoColeccion() == col.length) && (c.cantRefugios() == cant)) {
            resultado = true;
            for (int i = 0; resultado && (i < cant); i++) {
                if (!(col[i].equals(c.obtenerRefugio(i)))) resultado = false;
            }
        }
        return resultado;
    }
}