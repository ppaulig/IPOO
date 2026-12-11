class Racional extends Elemento {
    // Atributos de instancia
    private int num;
    private int den;

    // SERVICIOS
    // Constructor
    public Racional(int n, int d) {
        num = n;
        if (d != 0) den = d;
        else den = 1;
    }

    // Metodos
    // Comandos
    public void establecerNum(int n) {
        num = n;
    }
    public void establecerDen(int d) {
        if (d != 0) den = d;
    }
    // Consultas
    public int obtenerNum() {
        return num;
    }
    public int obtenerDen() {
        return den;
    }
    public boolean esComplemento(Elemento e) {
        boolean es;
        if (e != null && getClass() == e.getClass()) {
            Racional producto = new Racional (num * ((Racional) e).obtenerNum(), den * ((Racional) e).obtenerDen() );
            es = producto.obtenerNum() == producto.obtenerDen();
        }
        else es = false;
        return es;
    }
    public boolean esNeutro() {
        return num == 1 || den == 1;
    }
}