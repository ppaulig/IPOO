class Conjunto {
    // Atributos de instancia
    private Elemento[] ce;
    private int cantElementos; // elementos ligados, primer posicion disponible

    // SERVICIOS
    // Comandos
    public Conjunto(int max) {
        ce = new Elemento[max];
        cantElementos = 0;
    }

    // Metodos
    // Comandos
    public void insertar(Elemento e) {
        if (e != null && cantElementos < ce.length) {
            ce[cantElementos] = e;
            cantElementos++;
        }
    }
    // Consultas
    public Elemento obtener(int pos) {
        Elemento elemento;
        if (pos >= 0 && pos < cantElementos) elemento = ce[pos];
        else elemento = null;
        return elemento;
    }
    public boolean pertenece(Elemento e) {
        boolean existe = false;
        for (int i = 0; !existe && i < cantElementos; i++) {
            if (e != null && ce[i].esEquivalente(e)) existe = true;
        }
        return existe;
    }
    public boolean vacio() {
        return cantElementos == 0;
    }
    public boolean incluido(Conjunto c) {
        boolean todosPertenecen = true;
        if (c != null && c.cantElementos >= cantElementos) {
            for (int i = 0; todosPertenecen && i < c.cantElementos; i++) {
                if (i < cantElementos && !(ce[i].esEquivalente(c.obtener(i)))) todosPertenecen = false;
            }
        }
        return todosPertenecen;
    }
    public boolean esEquivalente(Conjunto c) {
        boolean equivalentes;
        if (c != null && c.cantElementos == cantElementos) {
            equivalentes = true;
            for (int i = 0; equivalentes && i < cantElementos; i++) {
                if (!(ce[i].esEquivalente(c.obtener(i)))) equivalentes = false;
            }
        }
        else equivalentes = false;
        return equivalentes;
    }
    public Conjunto union(Conjunto c) {
        Conjunto unidos;
        if (c != null) {
            int j = 0;
            int k = 0;
            unidos = new Conjunto(ce.length + c.ce.length);
            int cant = cantElementos + c.cantElementos;
            for (int i = 0; i < cant; i++) {
                if (j < cantElementos) {
                    unidos.insertar(ce[j]);
                    j++;
                }
                if (j >= cantElementos && k < c.cantElementos) {
                    unidos.insertar(c.obtener(k));
                    k++;
                }
            }
            
        }
        else unidos = this;
        return unidos;
    }
}