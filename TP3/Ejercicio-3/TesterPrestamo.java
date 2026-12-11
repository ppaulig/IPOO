class TesterPrestamo {
    public static void main(String []args) {

        // Preparar objetos de testeo
        Libro libro = new Libro("Orgullo y Prejuicio", "Jane Austen", "Planeta",'A' );
        // Primer prestamo
        Fecha fechaPrestamo1 = new Fecha(3, 4, 2026);
        Fecha fechaDevolucion1 = new Fecha(3, 9, 2026);
        Prestamo prestamo1 = new Prestamo(libro, fechaPrestamo1, fechaDevolucion1, "Paula General");
        // Segundo prestamo
        Fecha fechaPrestamo2 = new Fecha(12, 6, 2026);
        Fecha fechaDevolucion2 = new Fecha(12, 11, 2026);
        Prestamo prestamo2 = new Prestamo(libro, fechaPrestamo2, fechaDevolucion2, "Elizabeth Bennet");

        // Mostrar estado inicial de los objetos
        System.out.println("Mostrando estado inicial de los objetos..");
        System.out.println("Prestamo 1: " + prestamo1.toString());
        System.out.println("Prestamo 2: " + prestamo2.toString());

        // Testar consultas de la clase Prestamo
        Fecha fechaHoy = new Fecha(10, 10, 2026);
        System.out.println("La fecha de hoy es: " + fechaHoy);
        System.out.println("La devolucion del prestamo 1 esta atrasada?");
        System.out.println("Esperado: true, Obtenido: " + prestamo1.estaAtrasado(fechaHoy));
        System.out.println("La devolucion del prestamo 2 esta atrasada?");
        System.out.println("Esperado: false, Obtenido: " + prestamo2.estaAtrasado(fechaHoy));
        System.out.println("Cual es el prestamo mas antiguo?");
        System.out.println("Esperado: prestamo1 , Obtenido: " + prestamo1.masAntiguo(prestamo2)); // Como comparo objetos en el tester??? me lo devolvio bien sin el toString.
        System.out.println("Los prestamos son iguales?");
        System.out.println("Esperado: false, Obtenido: " + prestamo1.equals(prestamo2));
    }
}
