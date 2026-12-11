public class PulseraFitnessTester {
    public static void main(String args[]){
        System.out.println("TEST DE LA CLASE PULSERA FITNESS");

        System.out.println("Creando entorno de prueba..");
        PulseraFitness pulsera1 = new PulseraFitness(7);
        pulsera1.establecerCantPasos(0,8000);
        pulsera1.establecerCantPasos(1,12000);
        pulsera1.establecerCantPasos(2,12000);
        pulsera1.establecerCantPasos(3,9500);
        pulsera1.establecerCantPasos(4,10000);
        pulsera1.establecerCantPasos(5,11000);
        pulsera1.establecerCantPasos(6,6000);

        System.out.print("Estado inicial de pulsera1: ");
        for (int i = 0; i < pulsera1.obtenerCantDias(); i++) System.out.print(pulsera1.obtenerCantPasos(i) + " - ");
        System.out.println();

        System.out.println("Existen al menos 4 dias cumplidos?");
        System.out.println("Esperado: true, Resulado: " + pulsera1.alMenosNDiasCumplidos(4));
        System.out.println("Existen al menos 2 dias cumplidos?");
        System.out.println("Esperado: true, Resulado: " + pulsera1.alMenosNDiasCumplidos(2));
        System.out.println("Existen al menos 5 dias cumplidos?");
        System.out.println("Esperado: false, Resulado: " + pulsera1.alMenosNDiasCumplidos(5));
    
        System.out.println("FIN DEL TEST");
    }
}