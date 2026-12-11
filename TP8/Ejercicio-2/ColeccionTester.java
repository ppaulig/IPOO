class ColeccionTester {
    public static void main(String args[]) {
        System.out.println("TESTER Coleccion");
        System.out.println("Preparando datos de prueba...");
        Alumno alumno1 = new Alumno(162614, "Paula", 8.0);
        Coleccion coleccion = new Coleccion(4);
        coleccion.insertar(alumno1);
        Alumno alumno2 = new Alumno(153678, "Marta", 8.50);
        coleccion.insertar(alumno2);

        // Testing de metodos
        System.out.println("La coleccion es de longitud 4 y tiene 2 elementos: ");
        System.out.println("0: " + alumno1.toString());
        System.out.println("1: " + alumno2.toString());
        System.out.println("La coleccion esta llena?");
        System.out.println("Esperado: false, Obtenido: " + coleccion.estaLlena());
        System.out.println("Esta el alumno1 en la coleccion?");
        System.out.println("Esperado: true, Obtenido: " + coleccion.estaElemento(alumno1));

        System.out.println("FIN DEL TEST");
    }   
}