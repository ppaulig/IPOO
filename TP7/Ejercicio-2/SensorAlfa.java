class SensorAlfa extends Sensor {
    // Atributos de instancia
    protected double p3;
    protected double p4;

    // SERVICIOS
    // Constructor
    public SensorAlfa(double pU, double pD, double pT, double pC) {
        super(pU,pD);
        p3 = pT;
        p4 = pC;
    }

    // Metodos
    // Consultas
    public double obtenerP3() {
        return p3;
    }
    public double obtenerP4() {
        return p4;
    }
    public boolean riesgo() { // redefinicion
        return super.riesgo() || p4 > p3;
    }
    public boolean emergencia() { // redefinicion
        return p4 < max;
    }
    public boolean equals(Sensor s) {
        boolean resultado;
        if (s == this) resultado = true;
        else {
            if (s == null) resultado = false;
            else {
                if (s.getClass() != this.getClass()) resultado = false;
                else {
                    SensorAlfa alfa = (SensorAlfa) s;
                    resultado = super.equals(s) && alfa.obtenerP3() == p3 && alfa.obtenerP4() == p4;
                }

            } 
        }
        return resultado;
    }
    public SensorAlfa clone() {
        return new SensorAlfa(p1, p2, p3, p4);
    }
    public void copy(SensorAlfa s) {
        if (s != null) {
            p1 = s.obtenerP1();
            p2 = s.obtenerP2();
            p3 = s.obtenerP3();
            p4 = s.obtenerP4();
        }
    }   
}
