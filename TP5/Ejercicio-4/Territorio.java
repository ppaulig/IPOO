public class Territorio {
    // Atributos de instancia
    private Refugio [] [] tablero;

    //SERVICIOS
    // Constructor
    public Territorio(int nf, int nc) {
        // Requiere nf y nc mayores a 0
        tablero = new Refugio[nf][nc];
    }

    // Metodos
    // Comandos
    public boolean establecerRefugio(Refugio r, int f, int c) {
        boolean resultado = false;
        if ((f >= 0 && f < tablero.length) && (c >= 0 && c < tablero[0].length)) {
            tablero[f][c] = r;
            resultado = true;
        }
        return resultado;
    }
    // Consultas
    public int cantFilas() {
        return tablero.length;
    }
    public int cantColumnas() {
        return tablero[0].length;
    }
    public int cantRefugios() {
        int ligados =  0;
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero[0].length; j++) {
                if (tablero[i][j] != null) ligados++;
            }
        }
        return ligados;
    }
    public int filaMasPoblada() {
        int mayorRefugios = -1;
        int filaMayorRefugios = -1;
        for (int i = 0; (mayorRefugios < tablero[0].length) && (i < tablero.length); i++) {
            int contador = 0;
            for (int j = 0; j < tablero[0].length; j++) {
                if (tablero[i][j] != null) contador++;
            }
            if (contador > mayorRefugios) {
                mayorRefugios = contador;
                filaMayorRefugios = i;
            }
        }
        return filaMayorRefugios;
    }
    public boolean maximoNRefugiosHabitables(int f, int n) {
        boolean resultado = false;
        if (f >= 0 && f < tablero.length) {
            int habitables = 0;
            for (int j = 0; (habitables <= n ) && (j < tablero[0].length); j++) {
                if ((tablero[f][j] != null) && (tablero[f][j].esHabitable())) habitables++;
            }
            if (habitables <= n) resultado = true;
        }
        return resultado;
    }
    public int cantConDisponibilidadMayor(int m) {
        int contador = 0;
        for (int j = 0; j < tablero[0].length; j++) {
            boolean dispMayor = false;
            for (int i = 0; !dispMayor && (i < tablero.length); i++) {
                if (tablero[i][j].disponibilidad() > m) {
                    dispMayor = true;
                    contador++;
                }
            }
        }
        return contador;
    }
    public ColeccionRefugios coleccionFila() {
        ColeccionRefugios coleccion = new ColeccionRefugios(tablero.length);
        for (int i = 0; i < tablero.length; i++) {
            boolean ligada = false;
            for (int j = 0; !ligada && (j < tablero[0].length); j++) {
                if (tablero[i][j] != null) {
                    coleccion.insertarRefugio(tablero[i][j]);
                    ligada = true;
                }
            }
        }
        return coleccion;
    }
    public Territorio clone() {
        Territorio clon = new Territorio(tablero.length, tablero[0].length);
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero[0].length; j++) {
                if (tablero[i][j] != null) clon.tablero[i][j] = tablero[i][j].clone();
            }
        }
        return clon;
    }
}