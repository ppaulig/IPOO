public class TesterConsumoEdificio {
    public static void main(String args[]) {
       
        System.out.println("TESTER DE ConsumoEdificio");
        MedicionServicios medicion1 = new MedicionServicios(0, 5, 0);
        MedicionServicios medicion2 = new MedicionServicios(80, 90, 100);
        MedicionServicios medicion3 = new MedicionServicios(20, 25, 40);
        ConsumoEdificio consumoEdificio =  new ConsumoEdificio(4);
        consumoEdificio.registrarConsumo(medicion1, 1);
        consumoEdificio.registrarConsumo(medicion2, 2);
        consumoEdificio.registrarConsumo(medicion3, 3);
        System.out.println("Creamos un consumo de 4 pisos:");
        for (int i = 0; i < consumoEdificio.cantPosiciones(); i++) {
           if (i !=  3) System.out.println("Indice " + i + " - Piso  " + (i + 1) + ": " + consumoEdificio.obtenerMedicionServicios(i + 1).toString());
            else System.out.println("Indice 3 - Piso 4: Null");
        }

        // Test de metodos
        System.out.println("Cuantos pisos estan ocupados?:");
        System.out.println("Esperado: 3, Obtenido: " + consumoEdificio.cantRegistrosConsumo());
        System.out.println("Cual es el ultimo piso con costo mayor a 100:");
        System.out.println("Esperado: 3, Obtenido: " + consumoEdificio.ultimoPisoMayor(100));
        System.out.println("Todos los servicios de consumoEdificio son mayores a los de la medicion1?: "); 
        System.out.println("Esperado: false, Obtenido: " + consumoEdificio.todosMayores(medicion1));
    
        System.out.println("FIN DEL TEST");
    }
}
