class Historicos {
    // Atributos de clase
    private Jugador [] jugadoresHistoricos;
    int cant; // guarda el primer indice disponible / indica cuantos elementos validos hay almacenados

    // SERVICIOS
    // Constructor
    public Historicos(int n) {
        // Requiere n mayor a 0. 
        jugadoresHistoricos = new Jugador[n];
        cant = 0;
    }
    
    //Metodos
    // Comandos
    public void establecerJugador(Jugador j) {
        // Requiere que la colección no esté llena y j ligada
        jugadoresHistoricos[cant] = j;
        cant++;
    }
    public void ordenar() {
        if (cant > 1) {
            boolean ordenada = false;
            Jugador aux;
            int cambios;
            while (!ordenada){ 
                cambios = 0;
                for (int i = 0; i < cant - 1; i++) {
                    String nombre1 = jugadoresHistoricos[i].obtenerNombre();
                    String nombre2 = jugadoresHistoricos[i + 1].obtenerNombre();

                    if (nombre1.compareTo(nombre2) > 0) {
                        aux = jugadoresHistoricos[i];
                        jugadoresHistoricos[i] = jugadoresHistoricos[i + 1];
                        jugadoresHistoricos[i + 1] = aux;
                        cambios++;

                    }
                }
                if (cambios == 0) ordenada = true;
            }
        }
    }
    // Consultas
    public boolean estaLlena() {
        return cant == jugadoresHistoricos.length;
    }
    public int cantPosiciones() {
        return jugadoresHistoricos.length;
    }
    public int cantJugadores() {
        return cant;
    }
    public Jugador obtenerJugador(int p) {
        // Requiere p válida (dentro del cant)
        Jugador jugador = null;
        if (p >= 0 && p < cant) jugador = jugadoresHistoricos[p];
        return jugador;
    }
    public boolean mMayores(int g, int m)  {
        boolean resultado = false;
        if (m >= 0 && m <= cant) {
            int jugadores = 0;
            for (int i = 0; (jugadores <= m) && i < cant; i++) {
                if (jugadoresHistoricos[i].obtenerGolesConvertidos() > g) jugadores++; 
            }
            if (jugadores == m) resultado = true;
        }
        return resultado;
    }
    public boolean alMenosMMayores(int g, int m) {
        boolean alMenos = false;
        if (m >= 0 && m <= cant) {
            int jugadores = 0;
            for(int i = 0; !alMenos && i < cant; i++) {
                if (jugadoresHistoricos[i].obtenerGolesConvertidos() > g) jugadores++;
                if (jugadores >= m) alMenos = true;
            }
        }
        return alMenos;
    }
    public Historicos goleadores(int g) {
        Historicos goleadores = new Historicos(cant); 
        for (int i = 0; i < cant; i++) {
            if (jugadoresHistoricos[i].obtenerGolesConvertidos() > g) goleadores.establecerJugador(jugadoresHistoricos[i]);
        }
        return goleadores;
    }
}