class ColeccionOrdenada {
    // Atributos de instancia
    private Elemento [] t;
    private int cant; // cantidad de elementos ligados, primer posicion disponible

    // SERVICIOS
    // Constructor
    public ColeccionOrdenada(int max) {
        // Requiere max > 0
        t = new Elemento [max];
        cant = 0;
    }

    // Metodos
    // Comandos
    public void insertar(Elemento e) {
        // Asume que la estructura no está llena y e está ligada y no hay un elemento equivalente en la colección.
        t[cant] = e;
        cant++;
    }
    public void eliminar(Elemento e) {
        int pos = -1;
        // Buscas la posicion del elemento a eliminar
        for (int i = 0; pos == -1 && i < cant; i++) {
            if (t[i].esEquivalente(e)) pos = i;
        }

        if (pos != -1) {
            // Mueve 1 posicion hacia atras
            for (int i = pos + 1; i < cant; i++) {
                t[i - 1] = t[i];
            }
            cant--;
            t[cant] = null;
        }
    }
    // Consultas
    public boolean estaLlena() {
        return cant == t.length;
    }
    public boolean hayElementos() {
        return cant > 0;
    }
    public int cantElementos() {
        return cant;
    }
    public boolean existePosicion(int p) {
        return p >= 0 && p < cant;
    }
    public Elemento recuperarElemento(int p) {
        Elemento elemento;
        if (p >= 0 && p < cant) elemento = t[p];
        else elemento = null;
        return elemento;
    }
    public boolean estaElemento(Elemento e) {
        // Requiere e ligada
        boolean esta = false;
        for (int i = 0; !esta && i < cant; i++) {
            if (t[i].esEquivalente(e)) esta = true;
        }
        return esta;
    }
    public ColeccionOrdenada intercalar(ColeccionOrdenada c) {
        int cantTotal = cant + c.cantElementos();
        ColeccionOrdenada nuevaColeccion = new ColeccionOrdenada(cantTotal);
        int i = 0;
        int j = 0;
        for (int k = 0; k < cantTotal; k++) {
            if (t[i].esMayor(c.recuperarElemento(j))) {
                nuevaColeccion.insertar(c.recuperarElemento(j));
                j++;
            }
            else {
                nuevaColeccion.insertar(t[i]);
                i++;
            }
        }
        return nuevaColeccion;
    }
}