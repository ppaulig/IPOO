class PolizasOrdenadas {
    // Atributos de instancia
    private Poliza [] polOrd;
    private int n;

    // SERVICIOS
    // Constructor
    public PolizasOrdenadas(int max) {
        // Requiere max > 0
        polOrd = new Poliza[max];
        n = 0; // cantidad de polizas ligadas, primer indice disponible
    }

    // Metodos
    // Comandos
    public void insertar(Poliza pol) {
        // Requiere pol ligado, que la colección no tenga una póliza con el mismo número que pol y no está completa
        int pos = 0;
        while (pos < n && polOrd[pos].obtenerNroPoliza() < pol.obtenerNroPoliza()) {
            pos++;
        }
        for (int i = n; i > pos; i--) {
            polOrd[i] = polOrd[i - 1];
        }
        polOrd[pos] = pol;
        n++;
    }
    public void actualizar(int d, int h, int p) {
        // Requiere d <= h
        for (int i = 0; i < n; i++) {
            float costo = polOrd[i].obtenerCostoPoliza();
            if (costo > d && costo < h) polOrd[i].actualizarPorcentaje(p);
        }
    }
    public void copy(PolizasOrdenadas p) {
        if (p != null && p.cantElementos() == polOrd.length) {
            n = p.cantPolizas();
            for (int i = 0; i < polOrd.length; i++) {
                polOrd[i] = p.obtenerPoliza(i);
            }
        }
    }
    // Consultas
    public int cantPolizas() {
        return n;
    }
    public int cantElementos()  {
        return polOrd.length;
    }
    public boolean estaLlena() {
        return polOrd.length == n;
    }
    public boolean existePoliza(int nro) {
        boolean existe = false;
        for (int i = 0; !existe && i < n; i++) {
            if (polOrd[i].obtenerNroPoliza() == nro) existe = true;
        }
        return existe;
    }
    public Poliza obtenerPoliza(int pos) {
        Poliza resultado = null;
        if (pos >= 0 && pos < polOrd.length) {
            resultado = polOrd[pos];
        }
        return resultado;
    }
    public boolean equals(PolizasOrdenadas p) {
        boolean iguales = true;
        if (p != null && p.cantElementos() == polOrd.length) {
            for (int i = 0; iguales && i < polOrd.length; i++) {
                if (polOrd[i] != p.obtenerPoliza(i)) iguales = false;
            }
        }
        else iguales = false;
        return iguales;
    }
}