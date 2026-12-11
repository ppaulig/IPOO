class Tester {
    public static void main(String args[]) {
        System.out.println("TESTER MatrizRacional");
        System.out.println("Preparando el entorno de prueba..");
        MatrizRacional matriz = new MatrizRacional(3, 3);

        // Equivalen a 1
        Racional unoA = new Racional(1, 1);
        Racional unoB = new Racional(2, 2);
        Racional unoC = new Racional(5, 5);
        Racional unoD = new Racional(3, 3);
        Racional unoE = new Racional(4, 4);
        Racional unoF = new Racional(7, 7);

        // Distintos de 1
        Racional unMedio = new Racional(1, 2);
        Racional dosQuintos = new Racional(2, 5);

        matriz.establecer(0, 1, unoD);
        matriz.establecer(1, 1, unMedio);
        matriz.establecer(2, 1, unoE);
        matriz.establecer(0, 2, dosQuintos);
        matriz.establecer(1, 2, unoF);
        matriz.establecer(2, 2, null);

        System.out.println("n = 0 (esperado: 3): " + matriz.columnasConUnos(0));
        System.out.println("n = -1 (fuera de rango, esperado: 0): " + matriz.columnasConUnos(-1));
    }
}