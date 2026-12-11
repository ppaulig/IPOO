class Equipo {
    // Atributos de instancia
    private String nombre;
    private Jugador capitan;
    private int pG, pE, pP, gFavor, gContra;

    // SERVICIOS
    // Constructor
    public Equipo(String nom, Jugador cap) {
        // Requiere nom y cap ligados
        nombre = nom;
        capitan = cap;

    }

    // Metodos
    // Comandos
    public void incrementarPG(boolean jugoElCap) {
        pG++;
        if (jugoElCap) capitan.aumentarUnPartido();
    }
    public void incrementarPE(boolean jugoElCap) {
        pE++;
        if (jugoElCap) capitan.aumentarUnPartido();
    }
    public void incrementarPP(boolean jugoElCap) {
        pP++;
        if (jugoElCap) capitan.aumentarUnPartido();;
    }
    public void aumentarGFavor(int total, int delCap) {
        if (total > 0) gFavor += total;
        if (delCap > 0) capitan.aumentarGoles(delCap);
    }
    public void aumentarGcontra(int total) {
        if (total > 0) gContra += total;
    }
    // Consultas
    public String obtenerNombre() {
        return nombre;
    }
    public Jugador obtenerCapitan() {
        return capitan;
    }
    public int obtenerPG() {
        return pG;
    }
    public int obtenerPE() {
        return pE;
    }
    public int obtenerPP() {
        return pP;
    }
    public int obtenerGFavor() {
        return gFavor;
    }
    public int obtenerGContra() {
        return gContra;
    }
    public int obtenerPartidos() {
        return pE + pG + pP;
    } 
    public int obtenerPuntos() {
        return (pG * 3) + pE;

    }
    public Equipo mejorPuntaje(Equipo e) {
        Equipo mejorP = this;
        if (e != null) {
            if (e.obtenerPuntos() > this.obtenerPuntos()) mejorP = e;
            if (e.obtenerPuntos() == this.obtenerPuntos()) {
                if (e.obtenerGFavor() > this.obtenerGFavor()) mejorP = e;
                else if (e.obtenerGFavor() == this.obtenerGFavor() && (e.obtenerGContra() < this.obtenerGContra())) mejorP = e;
            }
        }
        return mejorP;
    }
    public Jugador capitanConMasGoles(Equipo e) {
        Jugador capMasGoles = capitan;
        if (e != null) {
            Jugador capitanE = e.obtenerCapitan();
            if (capitan != null) {
                if (capitanE.obtenerGolesConvertidos() > capitan.obtenerGolesConvertidos()) capMasGoles = capitanE;
            }
        }
        return capMasGoles;
    }
    public String toString() {
        return "{ Nombre: " + nombre + ", Capitan: " + capitan.toString() + ", Partidos ganados: " + pG + ", Partidos empatados: " + pE + ", Partidos perdidos: " + pP + ", Goles favor: " + gFavor + ", Goles contra: " + gContra + " }";
    }
    public boolean equals(Equipo e) {
        // Requiere e ligado
        return (nombre.equals(e.obtenerNombre())) && (capitan.equals(e.obtenerCapitan())) && (pE == e.obtenerPE()) && (pG == e.obtenerPG()) && (pP == e.obtenerPP()) && (gContra == e.obtenerGContra()) && (gFavor == e.obtenerGFavor());
    }
}