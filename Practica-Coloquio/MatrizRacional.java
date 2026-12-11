class MatrizRacional extends MatrizGenerica {
    public MatrizRacional(int n, int m) {
        super(n, m);
    }

    // Metodo
    public int columnasConUnos(int n) {
        int columnas = 0;
        if (n >= 0 && n < cantFilas()) {
            for (int j = 0; j < cantCol(); j++) {
                int elementos = 0;
                for (int i = 0; elementos < n && i < cantFilas(); i++) {
                    Racional racional = (Racional) obtener(i, j);
                    if (racional != null && ((racional.obtenerNum() / racional.obtenerDen()) == 1)) elementos++;
                    else elementos = 0;
                }
                if (elementos >= n) columnas++;
            }
        }
        return columnas;
    }
}