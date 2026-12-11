public class Refugio {
    // Atributos de clase
    protected static final int capacidadAlacena = 20;
    protected static final int cantidadCamas = 10;

    // Atributos de instancia
    protected int alimentos;
    protected int bebidas; // camas ocupadas
    protected int camas;

    // Constructor
    public Refugio(int a, int b, int c) {
        if ((a+b) > capacidadAlacena){
            alimentos = capacidadAlacena / 2;
            bebidas = capacidadAlacena / 2;
        }
        else {
            alimentos = a;
            bebidas = b;   
        }
        if (c > cantidadCamas){
            camas = cantidadCamas;
        }
        else camas = c;
    }

    // Comandos
    // consumirAlimento y consumirBebida requieren que la clase cliente haya controlado que hay alimento o bebida, según corresponda.
    public void consumirAlimento() {
        alimentos--;
    }
    public void consumirBebida() {
        bebidas--;
    }
    public boolean reponerAlimentos(int n) {
        if ((n > 0) && ((alimentos + bebidas + n) <= capacidadAlacena)){
            alimentos += n;
            return true;
        }
        else return false;
    }
    public boolean reponerBebidas(int n) {
        if ((n > 0) && ((alimentos + bebidas + n) <= capacidadAlacena)){
            bebidas += n;
            return true;
        }
        else return false;
    }
    public boolean desocuparCama() {
        if (camas > 0) {
            camas--;
            return true;
        }
        else return false;
    }
    public boolean ocuparCama() {
        if (camas < cantidadCamas) {
            camas++;
            return true;
        }
        return false;
    }

    // Consultas
    public int disponibilidad() {
        return (cantidadCamas - camas);
    }
    public int obtenerAlimentos() {
        return alimentos;
    }
    public int obtenerBebidas() {
        return bebidas;
    }
    public int obtenerCamas() {
        return camas;
    }
    public int diasSupervivencia() {
        if (alimentos < bebidas) return alimentos;
        else return bebidas;
    }
    public boolean mayorAlimentos(Refugio r) {
        if ((r != null) && (alimentos > r.obtenerAlimentos())) return true;
        else return false;
    }
    public boolean equals(Refugio r) {
        if ((r != null) && (alimentos == r.obtenerAlimentos()) && (camas == r.obtenerCamas()) && (bebidas == r.obtenerBebidas())) return true;
        else return false;
    }
    public boolean esHabitable() {
        if ((alimentos > 0) || (bebidas > 0) || ((cantidadCamas - camas) > 0)) return true;
        else return false;
    }
    public Refugio clone() {
        return new Refugio(alimentos, bebidas, camas);
    }
    @Override 
    public String toString() {
        return "Alimentos: " + alimentos + ", Bebidas: " + bebidas + ", Camas: " + camas;
    }
}

