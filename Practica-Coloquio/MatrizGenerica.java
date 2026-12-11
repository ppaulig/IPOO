class MatrizGenerica {
   // Atributos de instancia
   protected Elemento [] [] mat;
   
   // SERVICIOS
   // Constructor
   public MatrizGenerica(int n, int m) {
        // Requiere n y m > 0
        mat = new Elemento[n][m];
   }

   // Metodos
   // Comandos
   public void establecer(int f, int c, Elemento e) {
        if (f >= 0 && f < mat.length && c >= 0 && c < mat[0].length) mat[f][c] = e;
   }
   // Consultas
   public Elemento obtener(int f, int c) {
        Elemento elemento;
        if (f >= 0 && f < mat.length && c >= 0 && c < mat[0].length) elemento = mat[f][c];
        else elemento = null;
        return elemento;
   }
   public int cantFilas() {
        return mat.length;
   }
   public int cantCol() {
    return mat[0].length;
   }
   public boolean enTodasUnNeutro() {
        boolean todasFilas = true;
        for (int i = 0; todasFilas && i < mat.length; i++) {
            int neutros = 0;
            for (int j = 0; neutros <= 1 && j < mat[0].length; j++) {
                if (mat[i][j] != null && mat[i][j].esNeutro()) neutros++;
            }
            if (neutros != 1) todasFilas = false;
        }
        return todasFilas;
   }
   public boolean filaComplemento(int f, MatrizGenerica m) {
        //  Requiere que f sea una fila válida en las dos matrices y que las dos matrices tengan la misma cantidad de columnas.     
        boolean resultado;
        if (m != null) {
            resultado = true;
            for (int j = 0; resultado && j < mat[0].length; j++) {
                if (!(mat[f][j].esComplemento(m.obtener(f, j)))) resultado = false;
            }
        }
        else resultado = false;
        return resultado;
   }
}