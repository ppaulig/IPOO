class PlayaSurtidores {
    // Atributos de instancia
    private Surtidor [] tabla;

    // SERVICIOS
    // Constructor
    public PlayaSurtidores() {
        tabla = new Surtidor[10];
        for (int i = 0; i < tabla.length; i++) {
            tabla[i] = new Surtidor();
        }
    }
    public PlayaSurtidores(int n) { // Sobrecarga
        // Requiere n > 0
        tabla = new Surtidor[n];
    }

    // Metodos
    // Comandos
    public void establecerSurtidor(Surtidor s, int p) {
        // Requiere p valida
        tabla[p] = s; // No importa si p ya esta ocupada? 
    }
    public void establecerSurtidor(Surtidor s) {
        // Requiere que la tabla no este llena
        boolean ocupada = true;
        for (int i = 0; ocupada && (i < tabla.length); i++) {
            if (tabla[i] == null) {
                tabla[i] = s;
                ocupada = false;
            }
        }
    }
    public void llenaDepositos() {
        for (int i = 0; i < tabla.length; i++) {
            if (tabla[i] != null) {
                tabla[i].llenarDepositoGasoil();
                tabla[i].llenarDepositoPremium();
                tabla[i].llenarDepositoSuper();
            }
        }
    }
    public void agruparSurtidores() {
        int j = 0;
        for (int i = 0; i < tabla.length; i++) {
           if (tabla[i] != null) {
                tabla[j] = tabla[i];
                if (i != j) tabla[i] = null;
                j++;
           } 
        }
    }
    // Consultas
    public int cantPosiciones() {
        return tabla.length;
    }
    public int cantSurtidores() {
        int contador = 0;
        for (int i = 0; i < tabla.length; i++) {
            if (tabla[i] != null) contador++;
        }
        return contador;
    }
    public Surtidor obtenerSurtidor(int p) {
        // Requiere p valida
        return tabla[p];
    }
    public int cantMaximaCarga() {
        int contador = 0;
        for (int i = 0; i < tabla.length; i++) {
            if ((tabla[i] != null) && (tabla[i].depositosLlenos())) contador++;
        }
        return contador;
    }
    public boolean mismosNulos(PlayaSurtidores ps) {
        boolean igualNulos = true;

        if ((ps != null) && (ps.cantPosiciones() == tabla.length))
        for (int i = 0; igualNulos && (i < tabla.length); i++) {
            if (tabla[i] == null  || ps.obtenerSurtidor(i) == null) {
                if (!(tabla[i] == null && ps.obtenerSurtidor(i) == null)) igualNulos = false; 
            }
        }
        return igualNulos;
    }
    public PlayaSurtidores clone() {
        PlayaSurtidores clon = new PlayaSurtidores(tabla.length);
        for (int i = 0; i < clon.cantPosiciones(); i++) {
            clon.establecerSurtidor(tabla[i], i);
        }
        return clon;
    }
    public PlayaSurtidores nLigados(int n) {
        PlayaSurtidores secuencia = new PlayaSurtidores(n);
        int contador = 0;
        if (n <= tabla.length) {
            for (int i = 0; (contador < n) && (i < tabla.length ); i++) {
                if (tabla[i] != null) {
                    secuencia.tabla[contador] = tabla[i];
                    contador++;
                }
                else {
                    contador = 0;
                }
            }
        }
        if (contador < n) secuencia = null;
        return secuencia; 
    }

}