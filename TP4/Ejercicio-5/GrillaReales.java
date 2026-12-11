class GrillaReales {
    // Atributos de instancia
    private float [][] grilla;

    // SERVICIOS
    // Constructor
    public GrillaReales(int f, int c) {
        // Requiere f > 0 y c > 0
        grilla = new float [f][c];
    }

    // Metodos
    // Comandos
    public void establecerReal(int f, int c, float r) {
        // Requiere 0 <= f < cantFilas() y 0 <= c < cantColumnas()
        grilla[f][c] = r;
    }
    public void reemplazar(float r1, float r2) {
        for (int i = 0; i < grilla.length; i++) {
            for (int j = 0; j < grilla[0].length; j++) {
                if (grilla[i][j] == r1) grilla[i][j] = r2;
            }
        }
    }
    public void reemplazar(float r1, float r2, int f) {
        // Requiere 0 <= f <cantFilas()
        int ultimoIndice = -1;
        for (int j = 0; j < grilla[0].length; j++) {
            if (grilla[f][j] == r1) ultimoIndice = j;
        }

        if (ultimoIndice != -1) grilla[f][ultimoIndice] = r2;
    }
    public boolean intercambiarFilas(int f1, int f2) {
        boolean resultado = false;
        if ((f1 >= 0) && (f1 < grilla.length) && (f2 >= 0) && (f2 < grilla.length)) {
            for (int j = 0; j < grilla[0].length; j++) {
                float aux = grilla[f1][j];
                grilla[f1][j] = grilla[f2][j];
                grilla[f2][j] = aux;
            }
            resultado = true;
        }
        return resultado;
    }
    // Consultas
    public float obtenerReal(int f, int c) {
        // Requiere 0 <= f < cantFilas() y 0 <= c < cantColumnas().
        return  grilla[f][c];
    }
    public int cantFilas() {
        return grilla.length;
    }
    public int cantColumnas() {
        return grilla[0].length;
    }
    public float total() {
        float suma = 0;
        for (int i = 0; i < grilla.length; i++) {
            for (int j = 0; j < grilla[0].length; j++) {
                suma += grilla[i][j];
            }
        }
        return suma;
    }
    public float totalColumna(int c) {
        // Requiere 0 <= c < cantColumnas()
        float suma = 0;
        for (int i = 0; i < grilla.length; i ++) {
            suma += grilla[i][c];
        }
        return suma;
    }
    public boolean estaNum(float r) {
        boolean alMenos1 = false;
        for (int i = 0; (!alMenos1) && (i < grilla.length); i++) {
            for (int j = 0; (!alMenos1) && (j < grilla[0].length); j++) {
                if (grilla[i][j] == r) alMenos1 = true;
            }
        }
        return alMenos1;
    }
    public int cantidadMayores(float r) {
        int mayores = 0;
        for (int i = 0; i < grilla.length; i++) {
            for (int j = 0; j < grilla[0].length; j++) {
                if (grilla[i][j] > r) mayores++;
            }
        }
        return mayores;
    }
    public boolean esFilaCreciente(int f) {
        // Requiere 0 <= f < cantFilas()
        boolean creciente = true;
        for (int j = 0; creciente && (j < (grilla[0].length - 1)); j++) {
            if (grilla[f][j] >= grilla[f][j + 1]) creciente = false; 
        }
        return creciente;
    }
    public boolean hayNMayoresConsecutivos(int n, float r) { // NO LO ENTENDI. 
        boolean hayNconsecutivos = false;
        if (n <= grilla[0].length) {
            for (int i = 0; !hayNconsecutivos && i < grilla.length; i++) {
                int mayoresArConsec = 0;
                for (int j = 0; (mayoresArConsec <= n) && (j < grilla[0].length); j++) {
                    if (grilla[i][j] > r) mayoresArConsec++;
                    else mayoresArConsec = 0;
                }
                if (mayoresArConsec == n) hayNconsecutivos = true;
            }
        }
        return hayNconsecutivos;
    }
    public boolean esTranspuesta(GrillaReales g) {
        boolean resultado = true;
        GrillaReales transpuesta =  this.transpuesta();
        if ((g != null) && (g.cantColumnas() == transpuesta.cantColumnas()) && (g.cantFilas() == transpuesta.cantFilas())) {
            for (int i = 0; resultado && (i < transpuesta.cantFilas()); i++){
                for (int j = 0; resultado && (j < transpuesta.cantColumnas()); j++) {
                    if (transpuesta.obtenerReal(i, j) != g.obtenerReal(i, j)) resultado = false;
                }
            }
        }
        else resultado = false;
        return resultado;
    }
    public GrillaReales transpuesta() {
        GrillaReales grillaTranpuesta = new GrillaReales(grilla[0].length, grilla.length);
        for(int i = 0; i < grillaTranpuesta.cantFilas(); i++) {
            for (int j = 0; j < grillaTranpuesta.cantColumnas(); j++) {
                grillaTranpuesta.establecerReal(i, j, grilla[j][i]);
            }
        }
        return  grillaTranpuesta;
    }
}