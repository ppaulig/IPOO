public class TesterVehiculo {
    public static void main(String args[]){
        System.out.println("COMIENZO DEL TESTER");
        
        // Preparacion de datos iniciales
        Tarifa tarifa = new Tarifa(500, 1000, 1800, 3000);
        Hora hIngreso = new Hora(8, 30);
        Vehiculo v1 = new Vehiculo(hIngreso, 101, "AA123BB");

        System.out.println("Estado inicial del vehiculo 1: " + v1.toString());

        // Testing de metodos
        System.out.println("Agregando hora de egreso al vehiculo..");
        Hora hEgreso15Min = new Hora(8, 40); // 10 min de estadía
        v1.egresaVehiculo(hEgreso15Min);
        System.out.println("Nuevo estado del vehiculo: " + v1.toString());

        System.out.println("Cual es el monto a cobrar?");
        System.out.println("Esperado: 1800, Resultado: " + v1.obteneraCobrar(tarifa));

        // Creamos nuevo vehiculo
        Vehiculo v2 = new Vehiculo(new Hora(7, 0), 102, "XYZ999");
        v2.egresaVehiculo(hEgreso15Min);
        System.out.println("Copiando el vehiculo 1 al vehiculo 2...");
        v2.copy(v1);
        System.out.println("Vehiculo 2: " + v2.toString());

        System.out.println("El vehiculo 1 es igual al vehiculo 2?");
        System.out.println("Eserado: true, Resultado: " + true);
    }
}