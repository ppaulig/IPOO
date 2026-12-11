public class TesterCriatura {
    public static void main(String args[]){
        Refugio refugio1 = new Refugio(6,6, 3);

        // Criatura 1 y 2
        Criatura criatura1 = new Criatura(refugio1);
        Criatura criatura2 = new Criatura(refugio1);
        System.out.println("PRESENTAMOS A LAS CRIATURAS DEL REFUGIO:");
        System.out.println(criatura1.toString());
        System.out.println(criatura2.toString());

        // Testeo de comandos
        System.out.println("La criatura 1 camina 2 veces y bebe algo..");
        criatura1.caminar();
        criatura1.beber();
        criatura1.caminar();
        System.out.println("Nuevo estado de la criatura 1: " + criatura1.toString());
        System.out.println("La criatura 2 comio, bebio y se acosto a dormir");
        criatura2.comer();
        criatura2.beber();
        criatura2.dormir();
        System.out.println("Nuevo estado de la criatura 1: " + criatura2.toString());

        // Testeo de consultas
        System.out.println("Energia de la criatura 1: " + criatura1.obtenerEnergia());
        System.out.println("Caminatas de la criatura 1: " + criatura1.obtenerCaminatas());
        System.out.println("Humor de la criatura 1: " + criatura1.obtenerHumor());
        System.out.println("Energia de la criatura 2: " + criatura2.obtenerEnergia());
        System.out.println("Sigue durmiendo la criatura 2?: " + criatura2.estaDormido());
        System.out.println("Humor de la criatura 2: " + criatura2.obtenerHumor());
        System.out.println("La criatura 1 tiene mas energia que la 2? " + criatura1.mayorEnergia(criatura2));
    }
}