import java.util.Scanner;

class TesterPoliza {
    public static void main(String args[]){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el número de la poliza: ");
        int numeroPoliza = scanner.nextInt();
        System.out.print("Ingrese el incendio: ");
        float incendio = scanner.nextFloat();
        System.out.print("Ingrese el robo: ");
        float robo = scanner.nextFloat();

        scanner.close();

        if ((numeroPoliza >= 0) && (incendio >= 0) && (robo >= 0)){
            Poliza poliza1 = new Poliza(numeroPoliza, incendio, robo);
            poliza1.actualizarPorcentaje(20);
            poliza1.desactivar();
            poliza1.actualizarPorcentaje(10);
            poliza1.activar();

            System.out.println("Número de poliza = " + poliza1.obtenerNroPoliza());
            System.out.println("Costo = " + poliza1.obtenerCostoPoliza());
            System.out.println("Estado = " + poliza1.estaActiva());

            
        }
        else System.out.println("Los números ingresados deben ser positivos");

        Poliza poliza2 = new Poliza(111);
        poliza2.establecerRobo(1000);
        poliza2.establecerIncendio(1200);
        poliza2.actualizarPorcentaje(15);
        System.out.println("Número de la segunda poliza = " + poliza2.obtenerNroPoliza());
        System.out.println("Costo de la segunda poliza = " + poliza2.obtenerCostoPoliza());
    }

} 