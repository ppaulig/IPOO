
class Criatura {
   // Atributos de clase
   private static final int maxEnergia = 100;
   private static final int minEnergia = 0;
   private static final int consumoEnergia = 10;

   // Atributos de instancia
    private int energia;
    private Refugio refugio;
    private boolean despierto;
    private int caminatas;

    // SERVICIOS
    // Constructor
    public Criatura(Refugio r) {
        // Requiere r ligada.
        energia = maxEnergia;
        refugio = r;
        despierto = true;
        caminatas = 0;
    }

    // Comandos
    public void aumentarEnergia() {
        energia++;
        if (energia > maxEnergia) energia = maxEnergia;
    }
    public boolean comer() {
        boolean resultado = false;
        if (despierto && (refugio.obtenerAlimentos() > 0 )) {
            aumentarEnergia();
            refugio.consumirAlimento();
            resultado = true;
        }
        return resultado;
    }
    public boolean beber() {
        boolean resultado = false;
        if (despierto && (refugio.obtenerBebidas() > 0 )) {
            aumentarEnergia();
            refugio.consumirBebida();
            resultado = true;
        }
        return resultado;
    }
    public boolean dormir() {
        boolean resultado = false;
        if (despierto && (refugio.disponibilidad() > 0)) {
            refugio.ocuparCama();
            despierto = false;
            resultado = true;
        }
        return resultado;
    }
    public boolean despertar() {
        boolean resultado = false;
        if (!despierto) {
            despierto = true;
            refugio.desocuparCama();
            caminatas = 0;
            resultado = true;
        }
        return resultado;
    }
    public boolean caminar() {
        boolean resultado = false;
        if (despierto && ((energia - consumoEnergia) >= minEnergia)) {
            energia = energia - consumoEnergia;
            if (caminatas + 1 > 3) {
                if (refugio.disponibilidad() > 0) {
                    refugio.ocuparCama();
                    despierto = false;
                }
                else energia = minEnergia;
            }
            else caminatas++;
            resultado = true;
        }
        return resultado;
    }

    // Consultas
    public int obtenerEnergia() {
        return energia;
    }
    public int obtenerCaminatas() {
        return caminatas;
    }
    public Refugio obtenerRefugio() {
        return refugio;
    }
    public int obtenerHumor() {
        int humor;
        if (refugio.esHabitable()) {
            if (energia > 70) humor = 3;
            else {
                if (energia > 40) humor = 2;
                else humor = 1;
            }
        }
        else humor = 1;
        return humor;
    }
    public boolean estaDormido() {
        return !despierto;
    }
    public boolean mayorEnergia(Criatura c) {
        return ((c != null) && (energia > c.obtenerEnergia()));
    }
    public String toString() {
        return "[Energia: " + energia + ", Refugio: " + refugio.toString() + ", Despierto: " + despierto + ", Caminatas: " + caminatas + "]"; 
    }
}