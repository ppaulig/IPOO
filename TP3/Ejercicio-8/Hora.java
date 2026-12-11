class Hora {
    // Atributos de instancia
    private int hor, min;

    // SERVICIOS
    // Constructor
    public Hora(int h, int m) {
        // Requiere garantizar: hor, entero entre 7 y 22; min, entero entre 0 y 59.
        hor = h;
        min = m;
    }

    // Metodos
    // Comandos
    public void establecerHora(int c) {
        if (c >= 7 && c <= 22) hor = c;
    }
    public void establecerMinutos(int c) {
        if (c >= 0 && c <= 59) min = c;
    }
    public void copy(Hora h) {
        if (h != null) {
            hor = h.obtenerHora();
            min = h.obtenerMinutos();
        }
    }
    // Consultas
    public int obtenerHora() {
        return hor;
    }
    public int obtenerMinutos() {
        return min;
    }
    public boolean equals(Hora c) {
        // Requiere c ligado
        return (hor == c.obtenerHora()) && (min == c.obtenerMinutos());
    }
    public int diferenciaMinutos(Hora c) {
        int diferencia = -1;
        if (c != null){
            diferencia = ((hor * 60) + min) - ((c.obtenerHora() * 60) + c.obtenerMinutos());
        }
        return diferencia;
    }
    public boolean anterior(Hora c) {
        return (c != null) && (hor < c.obtenerHora());
    }
}