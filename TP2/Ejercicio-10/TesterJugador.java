public class TesterJugador {
    public static void main(String args[]) {
        Jugador jugador1 = new Jugador("Lionel Messi");
        jugador1.establecerGolesConvertidos(926);
        jugador1.establecerNroCamiseta(10);
        jugador1.establecerPosicion(10);
        jugador1.establecerPartidosJugados(1100);

        System.out.println("JUGADOR 1");
        System.out.println(jugador1.toString());

        System.out.println("¡Acaba de jugar un partido y marcar un gol!");
        jugador1.aumentarGoles(1);
        jugador1.aumentarUnPartido();
        System.out.println(jugador1.toString()); // Se espera ver: Goles convertidos: 927, Partidos jugados: 1101.

        Jugador jugador2 = jugador1.clone();
        System.out.println("¡Creamos un clon de Lionel Messi!");
        System.out.println("Son exactamente iguales?: " + jugador1.equals(jugador2));

        System.out.println("Creo que nos hemos confundido... es imposible que alguien pueda igualarlo.");
        jugador2.establecerGolesConvertidos(9);
        jugador2.establecerPartidosJugados(77);;
        System.out.println("JUGADOR 2");
        System.out.println(jugador2.toString());
        System.out.println("Messi tiene mas goles?: " + jugador1.masGoles(jugador2)); // Se espera true.

    }
}