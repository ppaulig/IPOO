public class TesterFecha {
    public static void main(String[] args) {
        // Objetos de prueba
        Fecha f1 = new Fecha(15, 5, 2024);
        Fecha f2 = new Fecha(10, 8, 2023);
        Fecha f3 = new Fecha(15, 5, 2024);

        System.out.println("f1: " + f1.toString());
        System.out.println("Día de f1: " + f1.obtenerDia());
        System.out.println("Mes de f1: " + f1.obtenerMes());
        System.out.println("Año de f1: " + f1.obtenerAnio());

        System.out.println("¿El año de f1 (2024) es bisiesto?: " + f1.esBisiesto()); // Esperado: true
        System.out.println("¿El año de f2 (2023) es bisiesto?: " + f2.esBisiesto()); // Esperado: false

        System.out.println("¿f2 es anterior a f1?: " + f2.esAnterior(f1)); // Esperado: true
        System.out.println("¿f1 es anterior a f2?: " + f1.esAnterior(f2)); // Esperado: false
        System.out.println("¿f1 y f3 tienen el mismo año?: " + f1.mismoAnio(f3)); // Esperado: true

        System.out.println("Modificando f1 a 25/12/2025...");
        f1.establecerDia(25);
        f1.establecerMes(12);
        f1.establecerAnio(2025);
        System.out.println("Nuevo estado de f1: " + f1.toString());
    }
}