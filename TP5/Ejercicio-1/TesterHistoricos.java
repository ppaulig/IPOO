class TesterHistoricos {
    public static void main(String args[]) {
        // Entorno inicial de prueba
        System.out.println("TESTER DE Historicos");
        Historicos historicos = new Historicos(5);
        Jugador jugador = new Jugador("Messi");
        jugador.establecerGolesConvertidos(1001);
        jugador.establecerNroCamiseta(10);
        jugador.establecerPosicion(10);
        jugador.establecerPartidosJugados(1200);
        historicos.establecerJugador(jugador);
        Jugador jugador2 = new Jugador("Tagliafico");
        jugador2.establecerGolesConvertidos(66);
        jugador2.establecerNroCamiseta(5);
        jugador2.establecerPosicion(5);
        jugador2.establecerPartidosJugados(580);
        historicos.establecerJugador(jugador2);

        System.out.println("Creamos una coleccion 'historicos' con 2 jugadores dentro.");
        System.out.println("Estado del jugador 1: " + jugador.toString());
        System.out.println("Estado del jugador 2: " + jugador2.toString());

        // Probando metodos
        System.out.println("Cuantos jugadores hay en la coleccion?:");
        System.out.println("Esperado: 2, Obtenido: " + historicos.cantJugadores());
        System.out.println("Hay al menos 1 jugador que supere los 1000 goles?:");
        System.out.println("Esperado: true, Obtenido: " + historicos.alMenosMMayores(1000, 1));
        
        System.out.println("FIN DEL TEST");
    }
}
