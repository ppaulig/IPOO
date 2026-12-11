class FilaSensores {
    // Atributos de instancia
    private Sensor [] fs;

    // SERVICIOS
    // Constructor
    public FilaSensores(int cant) {
        // Requiere cant > 0
        fs = new Sensor [cant];
    }

    // Metodos
    // Comandos
    public void establecerSensor(int p, Sensor s) {
        // Deberia verificar s ligado? o no importa si es null? porque no accede a los metodos.
        if (posicionValida(p)) fs[p - 1] = s;
    }
    public void intercambiar(int p1, int p2) {
        // Chequear que las posiciones no tienen un objeto nulo? o se intercambian igual
        if (posicionValida(p1) && posicionValida(p2)) {
            Sensor aux = fs[p1 - 1];
            fs[p1 - 1] = fs[p2 - 1];
            fs[p2 - 1] = aux;
        }
    }
    public void copy(FilaSensores a) {
        // Requiere que el parámetro a esté ligado,las dos filas tengan el mismo tamaño y que en ambas filas cada referencia esté ligada a un sensor.
        for (int i = 0; i < fs.length; i++) {
            fs[i].copy(a.obtenerSensor(i + 1));
        }
    }
    // Consultas
    public Sensor obtenerSensor(int p) {
        Sensor resultado = null;
        if (posicionValida(p)) {
            resultado = fs[p -1];
        }
        return resultado;
    }
    public boolean posicionValida(int p) {
        int indice = p - 1;
        return (indice >= 0) && (indice < fs.length);
    }
    public int cantFila() {
        return fs.length;
    }
    public int cantSensores() {
        int sensores = 0;
        for (int i = 0; i < fs.length; i++) {
            if (fs[i] != null) sensores++;
        }
        return sensores;
    }
    public int cantidadRiesgo() {
        // Requiere que todas las referencias esten ligadas
        int riesgos = 0;
        for (int i = 0; i < fs.length; i++) {
            if (fs[i].riesgo()) riesgos++;
        }
        return riesgos;
    }
    public boolean hayNRiesgo(int n) {
        // Requiere que todas las referencias esten ligadas
        boolean alMenosN = false;
        int riesgos = 0;

        if ((n >= 0) && (n < fs.length)){
            for (int i = 0; !alMenosN && (i < fs.length); i++) {
                if (fs[i].riesgo()) riesgos++;
                if (riesgos >= n) alMenosN = true;
            }
        }
        return alMenosN;
    }
    public boolean dosConsecutivosEmergencia() {
        // Requiere que todas las referencias esten ligadas
        boolean dosConsecutivos = false;
        for(int i = 0; !dosConsecutivos && (i < (fs.length - 1)); i++) {
            if (fs[i].emergencia() && fs[i + 1].emergencia()) dosConsecutivos = true;
        }
        return  dosConsecutivos;
    }
    public boolean equals(FilaSensores a) {
        // Requiere a ligado
        boolean resultado = true;
        if (fs.length == a.cantFila()) {
            for (int i = 0; resultado && (i < fs.length); i++) {
                if (fs[i] != a.obtenerSensor(i + 1)) resultado = false;
            }
        }
        else resultado = false;
        return resultado;
    }
    public FilaSensores clone() {
        FilaSensores clonFila = new FilaSensores(fs.length);
        for (int i = 0; i < clonFila.cantFila(); i++) {
            clonFila.establecerSensor(i + 1, fs[i].clone());
        }
        return clonFila;
    }
    public FilaSensores filaCompleta() {
        FilaSensores nuevaFila = new FilaSensores(fs.length);
        int contadorIndice = 0;

        for (int i = 0; i < fs.length; i++) {
            if (fs[i] != null) {
                nuevaFila.establecerSensor(contadorIndice, fs[i]);
                contadorIndice++;
            }
        }
        return nuevaFila;
    }   
}
