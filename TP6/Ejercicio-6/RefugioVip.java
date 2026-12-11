class RefugioVip extends Refugio {
    // Atributos de clase
    protected static final int capacidadSillones = 10;
    // Atributos de instancia
    protected int sillones;

    // SERVICIOS
    // Constructor
    public RefugioVip(int a, int b, int c, int s) {
        super(a, b, c);
        if (s > capacidadSillones) sillones = capacidadSillones;
        else {
            if (s >= 0) sillones = s;
            else sillones = 0;
        }
    }

    // Metodos
    // Comandos
    public boolean ocuparSillon() {
        boolean ocupar = true;
        if (sillones < capacidadSillones) sillones++;
        else ocupar = false;
        return ocupar;
    }
    public boolean desocuparSillon() {
        boolean desocupar = false;;
        if (sillones > 0) {
            desocupar = true;
            sillones--;
        }
        return desocupar;
    }
    // Consultas
    public int obtenerSillones() {
        return sillones;
    }
    public int disponibilidad() { // redefinicion
       return (super.disponibilidad() + (capacidadSillones - sillones));
    }
    public RefugioVip clone() {
        return new RefugioVip(alimentos, bebidas, camas, sillones);
    }
}