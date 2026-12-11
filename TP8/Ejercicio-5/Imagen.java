class Imagen extends MatrizGenerica {
    public Imagen(int nf, int nc) {
        super(nf, nc);
    }
    public boolean todosGrises() {
        boolean grises = true;
        for (int i = 0; grises && i < cantFilas(); i++) {
            for (int j = 0; grises && j < cantColumnas(); j++) {
                if (!(((Color) obtener(i, j)).esGris())) grises = false;
            }
        }
        return grises;
    }


}