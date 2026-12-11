class Conjunto {
    // Atributos de instancia
    protected Elemento [] co;
    protected int cant;

    // SERVICIOS
    // Constructor
    public Conjunto(int max) {
        // Requiere max > 0
        co = new Elemento[max];
        cant = 0;
    }

    // Metodos
    // Comandos
    public void insertar(Elemento e) {
        if (e != null && cant < co.length) {
            co[cant] = e;
            cant++;
        }
    }
    // Consultas
    public boolean pertenece(Elemento e) {
        boolean existe = false;
        for (int i = 0; !existe && i < cant; i++) {
            if (co[i].equals(e)) existe = true;
        }
        return existe;
    }
    public Conjunto interseccion(Conjunto c) {
        Conjunto conjInterseccion;
        if (c != null) {
            int max = Math.min(cant, c.cant);
            conjInterseccion = new Conjunto(max);

            for (int i = 0; i < cant; i++) {
                if (c.pertenece(co[i])) conjInterseccion.insertar(co[i]);
            }
        }
        else conjInterseccion = null;
        return conjInterseccion;
    }
    public boolean aloSumoNComplemento(int n, Elemento e) {
        boolean resultado;
        if (n >= 0) {
            int contador = 0;
            for (int i = 0; contador <= n && i < cant; i++) {
                if (co[i].complemento(e)) contador++;
            }
            resultado = contador <= n;
        }
        else resultado = false;
        return resultado;
    }
    public int cantElementos() {
        return cant;
    }
}