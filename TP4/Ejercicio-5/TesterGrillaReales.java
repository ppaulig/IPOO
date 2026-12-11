public class TesterGrillaReales {
    private static void mostrarGrilla(GrillaReales grilla) {
        for (int i = 0; i < grilla.cantFilas(); i++){
            for(int j = 0; j < grilla.cantColumnas(); j++){
                System.out.print(grilla.obtenerReal(i, j) + "  ");
            }
            System.out.println(); 
        }
    }
    public static void main(String []args) {
        System.out.println("TESTER DE GrillaReales");

        GrillaReales grilla1 = new GrillaReales(2, 2);
        grilla1.establecerReal(0, 0, 10);
        grilla1.establecerReal(0, 1, 11);
        grilla1.establecerReal(1, 0, 12);
        grilla1.establecerReal(1, 1, 13);
        System.out.println("Estado inicial de la grilla 1: ");
        mostrarGrilla(grilla1);

        System.out.println("Testeando metodos...");
        System.out.println("La fila 0 de la grilla 1 esta ordenada de manera creciente?: ");
        System.out.println("Esperado: true, Obtenido: " + grilla1.esFilaCreciente(0));
        System.out.println("Transpuesta de la grilla 1: ");
        mostrarGrilla(grilla1.transpuesta());

        System.out.println("FIN DEL TEST");

    }

}