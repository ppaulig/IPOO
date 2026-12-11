class Borde {
    // Atributos de instancia
    private int grosor;
    private Color color;

    // SERVICIOS
    // Constructor
    public Borde(int g, Color c) { // Enn el constructor chequeo c ligada????  o si no la voy a utlizar no se hace?
        // chequeo grosor > 0?? o si no lo pide no.
        grosor = g;
        color = c;
    }

    // Comandos
    public void establecerGrosor(int g) {
        grosor = g;
    }
    public void establecerColor(Color c) {
        // verifico c ligado? si no esta ligado no lo guardo?
        if (c != null) color = c;
    }
    public void copy(Borde b) {
        // Requiere b ligado
        grosor = b.obtenerGrosor();
        color = b.obtenerColor();
    }

    // Consultas
    public int obtenerGrosor() {
        return grosor;
    }
    public Color obtenerColor() {
        return color;
    }
    public Borde clone() {
        return new Borde(grosor, color);
    }
    public boolean equals(Borde b) {
        // Requiere b ligado
        return (grosor == b.obtenerGrosor()) && (color == b.obtenerColor());
    }
    public String toString() {
        return "{ Grosor: " + grosor + ", Color: " + color.toString() + " }";
    }
}
