public class SecuenciaEntrosTester {
    public static void poblarArreglo(SecuenciaEnteros arreglo, int valorInicial) {
        for (int i = 0; i < arreglo.cantElementos(); i++) arreglo.establecerEntero(i, ++valorInicial);
    }
    public static void mostrarArreglo(SecuenciaEnteros arreglo) {
        System.out.print(arreglo.obtenerEntero(0)); 
        for (int i = 1; i < arreglo.cantElementos(); i++) {
            System.out.print(" - " + arreglo.obtenerEntero(i));
        }
    }
    public static void main(String args[]) {
        // Preparamos el entorno de prueba
        SecuenciaEnteros secuencia1 = new SecuenciaEnteros(11);
        poblarArreglo(secuencia1, 5); 
        System.out.println("COMIENZO DEL TEST");
        System.out.println("Estado inicial de los objetos");
        System.out.print("Arreglo 1: ");
        mostrarArreglo(secuencia1);
        System.out.println();

        // Testing de metodos
        System.out.println("Reemplazar el entero 6 por 0:");
        System.out.println("Esperado: 0 - 7 - 8 - 9 - 10 - 11 - 12 - 13 - 14 - 15 - 16");
        secuencia1.reemplazar(6);
        System.out.print("Resultado: ");
        mostrarArreglo(secuencia1);
        System.out.println();
        System.out.println("Esta el numero 0 en el arreglo?: ");
        System.out.println("Esperado: true, Resultado: " + secuencia1.estaNum(0));
        System.out.println("Creando un clon de secuencia1...");
        SecuenciaEnteros clonSecuencia1 = secuencia1.clone();
        System.out.print("Clon: ");
        mostrarArreglo(clonSecuencia1);
        System.out.println();
        System.out.println("secuencia1 es igual a su clon?: ");
        System.out.println("Esperado: true, Resultado: " + secuencia1.equals(clonSecuencia1));
        System.out.println("FIN DEL TEST");
    }
}