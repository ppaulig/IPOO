import java.util.Scanner;

public class SimulacionSurtidor {
    public static void main(String args[]) {
        Surtidor surtidor1 = new Surtidor();

        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese la cantidad de iteraciones que desea realizar: ");
        int n = scanner.nextInt();

        for (int i = 1; i <= n; i++){
            System.out.println("Depósito de Super = " + surtidor1.obtenerLitrosSuper());
            System.out.println("Depósito de Gasoil = " + surtidor1.obtenerLitrosGasoil());
            System.out.println("Depósito de Premium = " + surtidor1.obtenerLitrosPremium());

            System.out.print("Ingrese una opción del 1 al 6: ");
            int opcion = scanner.nextInt();
            
            switch (opcion) {
                case 1:
                case 2: 
                case 3:
                    System.out.print("Ingrese la cantidad de litros a cargar: ");
                    int litros = scanner.nextInt();
                    if (litros > 0) {
                        if (opcion == 1) surtidor1.extraerGasoil(litros);
                        if (opcion == 2) surtidor1.extraerSuper(litros);
                        if (opcion == 3) surtidor1.extraerPremium(litros);
                    }
                    else System.out.println("La cantidad de litros debe ser mayor a 0.");
                    break;
                case 4: 
                    surtidor1.llenarDepositoGasoil();
                    break;
                case 5:
                    surtidor1.llenarDepositoSuper();
                    break;
                case 6:
                    surtidor1.llenarDepositoPremium();
                    break;
                default:
                    System.out.println("La opción ingresada no es válida.");
                    break;
            }   
        }
        scanner.close();
    }
}
