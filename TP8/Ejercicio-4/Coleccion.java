class Coleccion {
    // Atributos de instancia
    protected Elemento [] col;
    protected int cant; // cantidad de elementos ligados, primera posicion libre.

    // SERVICIOS
    // Constructor
    public Coleccion(int max) {
        // Requiere max > 0
        col = new Elemento[max];
        cant = 0;
    }

    // Metodos
    // Comandos
    public void insertar(Elemento e) {
        // Requiere que no está llena, e ligado y que no haya un elemento equivalente en la colección.
        col[cant] = e;
        cant++;
    }
    public void eliminar(Elemento e) {
        boolean existe = false;
        int pos;
        // Buscar la posicion a eliminar
        for (pos = 0; !existe && pos < cant; pos++) {
            if (col[pos].esEquivalente(e)) {
                existe = true;
            }
        }
        if (existe) {
            // Arrastrar para atras 1 posicion
            for (int i = pos + 1; i < cant; i++) {
                col[i - 1] = col[i];
            }
            cant--;
            col[cant] = null;
        }
    }
    // Consultas
    public boolean estaLlena() {
        return cant == col.length;
    }
    public boolean hayElementos() {
        return cant > 0;
    }
    public boolean existePosicion(int p) {
        return p >= 0 && p < cant;
    }
    public Elemento recuperarElemento(int p) {
        Elemento elemento;
        if (p >= 0 && p < cant) elemento = col[p];
        else elemento = null;
        return elemento;
    }
    public boolean estaElemento(Elemento e) {
        // Requiere e ligada
        boolean esta = false;
        for (int i = 0; !esta && i < cant; i++) {
            if (col[i].esEquivalente(e)) esta = true;
        }
        return esta;
    }

}