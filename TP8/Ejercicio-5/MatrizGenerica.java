class MatrizGenerica {
    // Atributos de instancia
    private Elemento [][] m; // matriz

    // SERVICIOS
    // Constructor
    public MatrizGenerica(int nf, int nc) {
        int filas, columnas;
        if (nf > 0) filas = nf;
        else filas = 1;
        if (nc > 0) columnas = nc;
        else columnas = 1;
        m = new Elemento[filas][columnas]; 
    }

    // Metodos
    // Comandos
    public void establecer(int f, int c, Elemento e) {
        if (e != null && f >= 0 && f < m.length && c >= 0 && c < m[0].length) m[f][c] = e;
    }
    // Consultas
    public Elemento obtener(int f, int c) {
        Elemento elemento;
        if (f >= 0 && f < m.length && c >= 0 && c < m[0].length) elemento = m[f][c];
        else elemento = null;
        return elemento;
    }
    public int cantFilas() {
        return m.length;
    }
    public int cantColumnas() {
        return m[0].length;
    }
    public boolean pertenece(Elemento e) {
        boolean existe = false;
        if (e != null) {
            for (int i = 0; !existe && i < m.length; i++) {
                for (int j = 0; !existe && j < m[0].length; j++) {
                    if (m[i][j].equals(e)) existe = true;
                }
            }
        }
        return existe;
    }
    public int contarElem(Elemento e) {
        int contador = 0;
        if (e != null) {
            for (int i = 0; i < m.length; i++) {
                for (int j = 0; j < m[0].length; j++) {
                    if (m[i][j].equals(e)) contador++;
                }
            }
        }
        return contador;
    }
    public boolean esEquivalente(MatrizGenerica c) {
        boolean equivalentes;
        if (c != null && c.cantFilas() == m.length && c.cantColumnas() == m[0].length) {
            equivalentes = true;
            for (int i = 0; equivalentes && i < m.length; i++) {
                for (int j = 0; equivalentes && j < m[0].length; j++) {
                    if (!(m[i][j].equals(c.obtener(i, j)))) equivalentes = false;
                }
            }
        }
        else equivalentes = false;
        return equivalentes;
    }
    public boolean esComplemento(MatrizGenerica c) {
        boolean equivalentes;
        if (c != null && c.cantFilas() == m.length && c.cantColumnas() == m[0].length) {
            equivalentes = true;
            for (int i = 0; equivalentes && i < m.length; i++) {
                for (int j = 0; equivalentes && j < m[0].length; j++) {
                    if (!(m[i][j].equals((c.obtener(i, j)).complemento()))) equivalentes = false;
                }
            }
        }
        else equivalentes = false;
        return equivalentes; 
    }
    public MatrizGenerica clone() {
      MatrizGenerica clonMatriz = new MatrizGenerica(m.length, m[0].length);
      for (int i = 0; i < m.length; i++) {
        for (int j = 0; j < m[0].length; j++) {
            clonMatriz.establecer(i, j, m[i][j].clone());
        }
      }  
      return clonMatriz;
    }
}