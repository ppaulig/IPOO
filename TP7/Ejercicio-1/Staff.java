class Staff {
    // Atributos de instancia
    private Rubrica [] s; // coleccion
    private int cant; // la cantidad de rubricas ligadas, la primer posicion disponible
   
    // SERVICIOS
    // Constructor
    public Staff(int max) {
        if (max > 0) s = new Rubrica[max];
        else s = new Rubrica[5];
        cant = 0;
    }

    // Metodos
    // Comandos
    public boolean agregarRubrica(Rubrica r) {
        boolean resultado;
        if (r != null && cant < s.length) {
            s[cant] = r;
            cant++;
            resultado = true;
        }
        else resultado = false;
        return resultado;
    }
    public void eliminar(int p) {
        for (int i = 0; i < cant; i++) {
            if (s[i].productividad() < p) {
                s[i] = null;
                cant--;
            }
        }
    }

    // Consultas
    public boolean estaLlena() {
        return cant == s.length;
    }
    public int cantPosiciones() {
        return s.length;
    }
    public int cantRubricas() {
        return cant;
    }
    public Rubrica obtenerRubrica(int p) {
        Rubrica encontrada;
        if (p >= 0 && p < s.length) encontrada = s[p];
        else encontrada = null;
        return encontrada;
    }
    public int contarMayorP(int p) {
        int contador = 0;
        for (int i = 0; i < cant; i++) {
            if (s[i].productividad() > p) contador++;
        }
        return contador;
    }
    public Staff totalMayorT(int t) {
        Staff nueva = new Staff(s.length);
        for (int i = 0; i < cant; i++) {
            if (s[i].total() > t) {
                nueva.agregarRubrica(s[i]);
            }
        }
        return nueva;
    }
    
}