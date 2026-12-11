class Tribu extends Conjunto {
    // SERVICIOS
    // Constructor
    public Tribu(int max) {
        super(max);
    }

    // Consultas
    public boolean hayTresDecrecientes() {
        int contadorSecuencias = 0;
        int contadorCriaturas = 0;
        int energiaAnterior = -1;
        for (int i = 0; contadorSecuencias <= 1 && i < cant; i++) {
            if (contadorCriaturas == 0) {
                energiaAnterior = ((Criatura) co[i]).obtenerEnergia();
                contadorCriaturas++;
            } 
            else {
                if (energiaAnterior > ((Criatura) co[i]).obtenerEnergia()) contadorCriaturas++;
                else contadorCriaturas = 0;
            }
            if (contadorCriaturas == 3) {
                contadorSecuencias++;
                contadorCriaturas = 0;
            }
        }
        return contadorSecuencias == 1;
    }
}