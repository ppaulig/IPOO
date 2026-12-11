public class TesterTableroSensores {
    private static void mostrarTablero(TableroSensores tablero) {
        for (int i = 0; i < tablero.cantFilas(); i++){
            for(int j = 0; j < tablero.cantColumnas(); j++){
                System.out.print((tablero.obtenerSensor(i, j)).toString() + "  ");
            }
            System.out.println(); 
        }
    }
    public static void main(String []args) {
        System.out.println("TESTER DE TableroSensores");

        TableroSensores tablero1 = new TableroSensores(2, 2);
        tablero1.establecerSensor(0, 0, new Sensor(5, 5));
        tablero1.establecerSensor(0, 1, new Sensor(66, 88.6));
        tablero1.establecerSensor(1, 0, new Sensor(0, 1000));
        tablero1.establecerSensor(1, 1, new Sensor(5, 5));
        System.out.println("Estado inicial del tablero 1: ");
        mostrarTablero(tablero1);

        System.out.println("Testeando metodos...");
        System.out.println("Todos los sensores del tablero estan en emergencia?: ");
        System.out.println("Esperado: false, Obtenido: " + tablero1.todosEnEmergencia());
        
        System.out.println("FIN DEL TEST");

    }

}