class TestrNominaEmpleados {
    public static void main(String args[]) {
        System.out.println("TESTER NominaEmpleados");
        System.out.println("Preparando los datos de prueba");
        Empleado empleado1 = new Empleado(162614, "Paula", 4, 11000);
        Empleado empleado2 = new Empleado(162615, "Mateo", 7, 10000);
        Empleado empleado3 = new Empleado(162616, "Facundo", 4, 11500);
        Empleado empleado4 = new Empleado(162617, "Amanda", 4, 9800);
        Empleado empleado5 = new Empleado(162618, "Juliana", 6, 10000);
        Empleado empleado6 = new Empleado(162619, "Juan", 8, 8600);
        Empleado tecnico7 = new Tecnico(162620, "Santiago", 6, 9000);

        NominaEmpleados nomina = new NominaEmpleados(7);
        nomina.insertar(empleado1);
        nomina.insertar(empleado2);
        nomina.insertar(empleado3);
        nomina.insertar(empleado4);
        nomina.insertar(empleado5);
        nomina.insertar(empleado6);
        nomina.insertar(tecnico7);

        System.out.println("Cuanto es la suma de los sueldos de los empleados?");
        System.out.println("Esperado: 390100, Obtenido: " + nomina.sumarSueldos());

    }
}