class RubricaProgramador extends Rubrica{
    // Atributos de instancia
    protected int lineasCodigo;

    // SERVICIOS
    // Constructor
    public RubricaProgramador(int l, int c, int a, int r, int lc) {
        super(l, c, a, r);
        if (lc >= 0) lineasCodigo = lc;
        else lineasCodigo = 0;
    }

    // Metodos
    // Comandos
    public void aumentarLineasCodigo(int p) {
        if (p >= 0) lineasCodigo += p;
    }
    // Consultas
    public int obtenerLineasCodigo() {
        return lineasCodigo;
    }
    public String toString() { // redefinicion
        return super.toString() + ", Lineas de codigo: " + lineasCodigo; 
    }
    public double productividad() { // redefinicion
        return ((comunicacion * 1.5) + (autonomia * 3) + (responsabilidad * 5) + (lineasCodigo / 10000.0));
    }
}
