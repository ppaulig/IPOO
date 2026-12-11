public class Jugador {
    // Atributos de instancia
    private String nombre;
    private int nroCamiseta;
    private int posicion;
    private int golesConvertidos;
    private int partidosJugados;

    // SERVICIOS
    // Constructor
    public Jugador(String nom){
        nombre = nom;
    }

    // Comandos
    public void establecerNroCamiseta(int n) {
        nroCamiseta = n;
    }
    public void establecerPosicion(int n) {
        posicion = n;
    }
    public void establecerGolesConvertidos(int n) {
        golesConvertidos = n;
    }
    public void establecerPartidosJugados(int n) {
        partidosJugados = n;
    }
    public void aumentarGoles(int n) {
        golesConvertidos += n;
    }
    public void aumentarUnPartido() {
        partidosJugados++;
    }

    // Consultas
    public String obtenerNombre() {
        return nombre;
    }
    public int obtenerNroCamiseta() {
        return nroCamiseta;
    }
    public int obtenerPosicion() {
        return posicion;
    }
    public int obtenerGolesConvertidos() {
        return golesConvertidos;
    }
    public int obtenerPartidosJugados() {
        return partidosJugados;
    }
    public int promedioGolesXPart() {
        return (golesConvertidos / partidosJugados);
    }
    public boolean masGoles(Jugador j) {
        // Verifica que j este ligado.
        return (j != null) && (golesConvertidos > j.obtenerGolesConvertidos());
    }
    public Jugador jugConMasGoles(Jugador j) {
        // Requiere j ligado.
        if (golesConvertidos > j.obtenerGolesConvertidos()) return this;
        else return j;
    }
    public String toString() {
        return "{ Nombre : " + nombre + ", Nro camiseta: " + nroCamiseta + ", Posicion: " + posicion + ", Goles convertidos: " + golesConvertidos + ", Partidos jugados: " + partidosJugados + " }"; 
    }
    public Jugador clone() {
        Jugador clonJugador = new Jugador(nombre);
        clonJugador.establecerNroCamiseta(nroCamiseta);
        clonJugador.establecerPosicion(posicion);
        clonJugador.establecerGolesConvertidos(golesConvertidos);
        clonJugador.establecerPartidosJugados(partidosJugados);
        return clonJugador;
    }
    public boolean equals(Jugador j) {
        // Requiere j ligado
        return (nombre.equals(j.obtenerNombre())) && (nroCamiseta == j.obtenerNroCamiseta()) && (posicion == j.obtenerPosicion()) && (golesConvertidos == j.obtenerGolesConvertidos()) && (partidosJugados == j.obtenerPartidosJugados());
    }
}


