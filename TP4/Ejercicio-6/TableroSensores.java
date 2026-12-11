class TableroSensores {
    // Atributos de instancia
    private Sensor [][] grilla;

    // SERVICIOS
    // Constructor
    public TableroSensores(int cantFil, int cantCol) {
        //  Requiere cantFil, cantCol > 0
        grilla = new Sensor [cantFil][cantCol];
    }

    // Metodos 
    // Comandos
    public void establecerSensor(int f, int c, Sensor s) {
        // Requiere 0 <= f < cantFilas() y 0 <= c <cantColumnas().
        // Chequear s ligado? o no importa?
        grilla[f][c] = s;
    }
    public void intercambiar(int f1, int f2) {
        // Requiere 1 <=  f1,f2 <= cantFilas().
        int f1Parsed = f1 - 1;
        int f2Parsed = f2 - 1;
        if (f1 != f2){
            for (int j = 0; j < grilla[0].length; j++) {
                Sensor aux = grilla[f1Parsed][j];
                grilla[f1Parsed][j] = grilla[f2Parsed][j];
                grilla[f2Parsed][j] = aux;
            }
        }
    }
    public void copy(TableroSensores t) {
       if ((t != null) && (grilla.length == t.cantFilas()) && (grilla[0].length == t.cantColumnas())) {
        for (int i = 0; i < grilla.length; i++) {
            for (int j = 0; j < grilla[0].length; j++) {
                grilla[i][j] = t.obtenerSensor(i, j);
            }
        }
       }
    }
    // Cosultas
    public int cantFilas() {
        return grilla.length;
    }
    public int cantColumnas() {
        return grilla[0].length;
    }

    public Sensor obtenerSensor(int f, int c) {
        // Requiere 0 <= f < cantFilas() y 0 <= c < cantColumnas()
        return grilla[f][c];
    }
    public int cantidadFilasRiesgo() {
        int filasEnRiesgo = 0;
        boolean alMenos1;
        for (int i = 0; i < grilla.length; i++) {
            alMenos1 = false;
            for (int j = 0; !alMenos1 && (j < grilla[0].length); j++) {
                if ((grilla[i][j] != null) && (grilla[i][j].riesgo())) alMenos1 = true;
            }
            if (alMenos1) filasEnRiesgo++;
        }
        return filasEnRiesgo;
    }
    public boolean todosEnEmergencia() {
        boolean todos = true;
        for (int i = 0; todos && (i < grilla.length); i++) {
            for (int j = 0; todos && j < grilla[0].length; j++) {
                if ((grilla[i][j] != null && (!(grilla[i][j].riesgo()))) || (grilla[i][j] == null)) todos = false;
            }
        }
        return todos;
    }
    public boolean hayNRiesgoCol(int c, int n) {
        //  Requiere 0 <= c < cantColumnas()
        int riesgos = 0;
        boolean resultado;
        for (int i = 0; (riesgos <= n) && (i < grilla.length); i++) {
            if ((grilla[i][c] != null) && (grilla[i][c].riesgo())) riesgos++;
        }
        if (riesgos <= n) resultado = true;
        else resultado = false;
        return resultado;
    }
    public boolean dosConsecutivosEmergenciaFila(int f) {
        // Requiere 0 <= f < cantFilas()
        boolean riesgosConsecutivos = false;
        for (int j = 0; !riesgosConsecutivos && (j < (grilla[0].length - 1)); j++) {
            if ((grilla[f][j] != null) && (grilla[f][j + 1] != null)) {
                if (grilla[f][j].riesgo() && grilla[f][j + 1].riesgo()) riesgosConsecutivos = true;
            }
        }
        return riesgosConsecutivos;
    }
    public int contarCoincidencias(TableroSensores gs) {
        int coincidencias = 0;
        if (gs != null){ 
            int filas = Math.min(grilla.length, gs.cantFilas());
            int columnas = Math.min(grilla[0].length, gs.cantColumnas());
            for (int i = 0; i < filas; i++) {
                for (int j = 0; j < columnas; j++) {
                    if (grilla[i][j] != null && grilla[i][j].equals(gs.obtenerSensor(i, j))) coincidencias++;
                }
            }
        }
        return coincidencias;
    }
    public boolean equals(TableroSensores t) {
        boolean iguales = true;
        if (t != null && grilla.length == t.cantFilas() && grilla[0].length == t.cantColumnas()){
            for (int i = 0; iguales && i < grilla.length; i++) {
                for (int j = 0; iguales && j < grilla[0].length; j++) {
                    if (grilla[i][j].equals(t.obtenerSensor(i, j))) iguales = false;
                }
            }
        }
        else iguales = false;
        return iguales;
    }
    public TableroSensores clone() {
        TableroSensores clonTablero = new TableroSensores(grilla.length, grilla[0].length);
        for (int i = 0; i < clonTablero.cantFilas(); i++) {
            for (int j = 0; j < clonTablero.cantColumnas(); j++) {
                clonTablero.establecerSensor(i, j, grilla[i][j].clone());
            }
        }
        return clonTablero;
    }
}