class Agencia {
    // Atributos de clase
    private Alojamiento [] alojamientos;
    
    // SERVICIOS
    // Constructor
    public Agencia(int n) {
        if (n > 0) alojamientos = new Alojamiento[n];
        else alojamientos = new Alojamiento[1];
    }

    // Metodos
    // Comandos
    public boolean insertarAlojamiento(Alojamiento aloj, int pos) {
        // Requiere pos valida y aloj ligado
        boolean resultado;
        int contador = 0;
        for (int i = 0; contador == 0 && i < alojamientos.length; i++) {
            if (alojamientos[i] != null && alojamientos[i].obtenerId() == aloj.obtenerId()) contador++;
        }
        if (contador == 0) {
            alojamientos[pos] = aloj;
            resultado = true;
        }
        else resultado = false;
        return resultado;
    }

    public void eliminarAlojamiento(int pos) {
        // Requiere pos valida
        alojamientos[pos] = null;
    }

    public void eliminarAlojamiento(Alojamiento aloj) {
      // Requiere aloj ligada
      boolean encontrado = false;
      for (int i = 0; !encontrado && i < alojamientos.length; i++) {
            if (alojamientos[i] != null && alojamientos[i].obtenerId() == aloj.obtenerId()) {
                alojamientos[i] = null;
                encontrado = true;
            }
      }  
    }
    // Consultas
    public int cantAlojamientos() {
        int ligadas = 0;
        for (int i = 0; i < alojamientos.length; i++) {
            if (alojamientos[i] != null) ligadas++;
        }
        return ligadas;
    }
    public int tamanioTabla() {
        return alojamientos.length;
    }
    public Alojamiento recuperarAlojamiento (int pos) {
        // Requiere pos valida
        return alojamientos[pos];
    }
    public int recuperarPosicion(Alojamiento aloj) {
        // Requiere aloj ligada
        int posicion = -1;
        for (int i = 0; posicion == -1 && i < alojamientos.length; i++) {
            if (alojamientos[i] != null && alojamientos[i].obtenerId() == aloj.obtenerId()) posicion = i;
        }
        return posicion;
    }
    public Alojamiento estaAlojamiento(int c) {
        Alojamiento aloj = null;
        boolean encontrado = false;
        for (int i = 0; !encontrado && i < alojamientos.length; i++) {
            if (alojamientos[i] != null && alojamientos[i].obtenerId() == c) {
                aloj = alojamientos[i];
                encontrado = true;
            }
        }
        return aloj;
    }
    public boolean estaLlena() {
        boolean todasLigadas = true;
        for (int i = 0; todasLigadas && i < alojamientos.length; i++) {
            if (alojamientos[i] == null) todasLigadas = false;
        }
        return todasLigadas;
    }
    public boolean hayAlojamientos() {
        boolean alMenosUna = false;
        for (int i = 0; !alMenosUna && i < alojamientos.length; i++) {
            if (alojamientos[i] != null) alMenosUna = true;
        }
        return alMenosUna;
    }
}