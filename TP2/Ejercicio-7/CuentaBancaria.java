class CuentaBancaria{
    //Atributos de clase
    private static final int maxDescubierto = 1000;

    //Atributos de instancia
    private int codigo;
    private float saldo;

    // Constructores
    public CuentaBancaria(int cod){
        codigo = cod; saldo = 0; 
    }
    public CuentaBancaria(int cod, float sal){
        codigo = cod; saldo = sal; 
    }

    // Comandos
    public void depositar(float mto){
        saldo = saldo + mto; 
    }
    public void extraer(float mto){
        if (puedeExtraer(mto))
        saldo = saldo - mto; 
    }

    // Consultas
    public int obtenerCodigo(){
        return codigo; 
    }
    public float obtenerSaldo(){
        return saldo;
    }
    public String toString(){
        return codigo + " " + saldo;
    }
    public boolean puedeExtraer(float mto){
        boolean puede = false;
        if ((-1)*(saldo-mto)<=maxDescubierto)
            puede = true;
        return puede; 
    }
}
