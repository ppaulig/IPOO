public class  Sensor {
    // Atributos de clase
    protected static final double max = 0.01;
    
    // Atributos de instancia
    protected double p1;
    protected double p2;

    // Constructor
    public Sensor(double p1, double p2){
        this.p1 = p1;
        this.p2 = p2;
        // Los parametros tienen igual nombre que los atributos, debemos usar .this para que no se oculten los atributos.
    }

    // Comandos
    public void establecerP1(double p) {
        p1 = p;
    }
    public void establecerP2(double p) {
        p2 = p;
    }
    public void copy(Sensor s) {
        if (s != null){
            p1 = s.obtenerP1();
            p2 = s.obtenerP2();
        }
    }

    // Consultas
    public double obtenerP1() {
        return p1;
    }
    public double obtenerP2() {
        return p2;
    }
    public boolean riesgo() {
        return (p2 > p1);
    }
    public boolean emergencia() {
        return (p1 < max);
    }
    public boolean equals(Sensor s) {
        boolean ig;
        if (this == s)
            ig = true;
        else if (s == null)
            ig = false;
          else if(getClass()!= s.getClass())
                ig = false;
            else {
                ig = p1 == s.obtenerP1() && p2 == s.obtenerP2();
            }
        return ig;
    }
    public Sensor clone() {
        return new Sensor(p1, p2);
    }
}