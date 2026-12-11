public class SecuenciaEnteros {
    // Atributos de instancia
    private int [] sec;

    // SERVICIOS
    // Constructor
    public SecuenciaEnteros(int cant) {
        // Requiere cant > 10
        sec = new int[cant];
    }

    // Metodos
    // Comandos
    public void establecerEntero(int p, int n) {
        // Requiere 0 <= p <cantElementos()
        sec[p] = n;
    }
    public void reemplazar(int n1, int n2) {
        for (int i = 0; i < sec.length; i++) {
            if (sec[i] == n1) sec[i] = n2;
        }
    }
    public void reemplazar(int n) {
        int indicePrimera = -1;
        int indiceUltima = -1;
        for(int i = 0; i < sec.length; i++) {
            if (sec[i] == n) {
                if (indicePrimera == -1) {
                    indicePrimera = i;
                    sec[i] = 0;
                }
                else indiceUltima = i;
            }
        }
        if (indiceUltima != -1) sec[indiceUltima] = 0;
    }
    public boolean intercambiar(int p1, int p2) {
        boolean resultado = false;
        if (((p1 >= 0) && (p1 < sec.length)) && (p2 >= 0) && (p2 < sec.length)) {
            int aux = sec[p1];
            sec[p1] = sec[p2];
            sec[p2] = aux;
            resultado = true;
        }
        return resultado;
    }
    public boolean copy(SecuenciaEnteros a) {
        boolean resultado = false;
        if (a != null && (sec.length == a.cantElementos())) {
            for (int i = 0; i < sec.length; i++) sec[i] = a.obtenerEntero(i);
            resultado = true;
        }
        return resultado;
    }
    // Consultas
    public int obtenerEntero(int p) {
        // Requiere 0 <= p <cantElementos().
        return sec[p];
    }
    public int cantElementos() {
        return sec.length;
    }
    public int total() {
        int suma = 0;
        for (int i = 0; i < sec.length; i++) suma += sec[i];
        return suma;
    }
    public boolean estaNum(int n) {
        boolean igualAn = false;
        for(int i = 0; !igualAn && i < sec.length; i++ ) {
            if (sec[i] == n) igualAn = true;
        }
        return igualAn;
    }
    public int cantidadMayores(int n) {
        int mayores = 0;
        for (int i = 0; i < sec.length; i++) {
            if (sec[i] > n) mayores ++;
        }
        return mayores;
    }
    public boolean mitadMayores(int n) {
        int mitad = sec.length / 2;
        boolean mitadMayores = false;
        int mayores = 0;
        for (int i = 0; !mitadMayores && i < sec.length; i++) {
            if (sec[i] > n) mayores++;
            if (mayores >= mitad) mitadMayores = true;
        }
        return mitadMayores;

    }
    public boolean equals(SecuenciaEnteros a) {
        boolean iguales = true;
        if ((a != null) && (sec.length == a.cantElementos())) {
            for (int i = 0; iguales && i < sec.length; i++) {
                if (sec[i] != a.obtenerEntero(i)) iguales = false;
            }
        }
        else iguales = false;
        return iguales;
    }
    public SecuenciaEnteros clone() {
        SecuenciaEnteros objetoSec = new SecuenciaEnteros(sec.length);
        objetoSec.copy(this);
        return objetoSec;
    }
}
