public class Color extends Elemento {
    // Atributo de clase
    private static final int valorMaximo = 255;

    // Atributos de instancia
    private int rojo;
    private int azul;
    private int verde;

    // SERVICIOS
    // Constructores
    public Color(){
        // Inician en blanco.
        rojo = valorMaximo;
        azul = valorMaximo;
        verde = valorMaximo;
    }
    public Color(int r, int a, int v){
        if (r > valorMaximo || r < 0 || a > valorMaximo || a < 0 || v > valorMaximo || v < 0) {
            // Si se salen del rango, inician en blanco.
            rojo = valorMaximo;
            azul = valorMaximo;
            verde = valorMaximo;    
        }
        else {
            rojo = r;
            azul = a;
            verde = v;
        }
    }

    // Comandos
    public void variar(int val) {
        variarRojo(val);
        variarAzul(val);
        variarVerde(val);
    }
    public void variarRojo(int val) {
        rojo = rango(val + rojo);
    }
    public void variarAzul(int val) {
        azul = rango(val + azul);
    }
    public void variarVerde(int val) {
        verde = rango(val + verde);
    }
    public void establecerRojo(int val) {
        rojo = rango(val);
    }
    public void establecerAzul(int val) {
        azul = rango(val);
    }
    public void establecerVerde(int val) {
        verde = rango(val);
    }
    public void copy(Color c) {
        if (c != null) {
            rojo = c.obtenerRojo();
            azul = c.obtenerAzul();
            verde = c.obtenerVerde();
        }
    }

    // Consultas
    public int obtenerRojo() {
        return rojo;
    }
    public int obtenerAzul() {
        return azul;
    }
    public int obtenerVerde() {
        return verde;
    }
    public boolean esRojo() {
        return ((rojo == valorMaximo) && (verde == 0) && (azul == 0));
    }
    public boolean esGris() {
        return (rojo == verde && rojo == azul);
    }
    public boolean esNegro() {
        return ((rojo == 0) && (azul == 0) && (verde == 0));
    }
    public Elemento complemento() {
        return new Color(valorMaximo - rojo, valorMaximo - azul, valorMaximo - verde);
    }
    public boolean equals(Elemento p) {
        // Requiere p de clase Color
        Color c = (Color) p;
        if (c != null) return ((rojo == c.obtenerRojo()) && (azul == c.obtenerAzul()) && (verde == c.obtenerVerde()));
        else return false;
    }
    public Elemento clone() {
        return new Color(rojo, azul, verde);
    }
    private int rango(int suma) {
        if (suma < 0) return 0;
        if (suma > valorMaximo) return valorMaximo;
        return suma;
    }
    public String toString() {
        return "{ Rojo: " + rojo + ", Azul: " + azul + ", Verde: " + verde + " }";
    }
}