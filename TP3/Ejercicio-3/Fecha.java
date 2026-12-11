public class Fecha {
    // Atributos de instancia
    private int dia;
    private int mes;
    private int anio;

    // SERVICIOS
    // Constructor
    public Fecha(int d, int m, int a) {
        // Aca debemos chequear por ejemplo que no sean negativos si el enunciado no lo dice? o esas validaciones podemos obviarlas?   
        dia = d;
        mes = m;
        anio = a;        
    }

    // Comandos
    public void establecerDia(int d) {
        dia = d;
    }
    public void establecerMes(int m) {
        mes = m;
    }
    public void establecerAnio(int a) {
        anio = a;
    }

    // Consultas
    public int obtenerDia() {
        return dia;
    }
    public int obtenerMes() {
        return mes;
    }
    public int obtenerAnio() {
        return anio;
    }
    public boolean esBisiesto() {
        return (((anio % 4) == 0) && ((anio % 100) != 0)) || ((anio % 400) == 0);
    }
    public boolean equals(Fecha f) {
        return (f != null) && (dia == f.obtenerDia()) && (mes == f.obtenerMes()) && (anio == f.obtenerAnio()); 
    }
    public boolean mismoAnio(Fecha f) {
        return (f != null) && (anio == f.obtenerAnio());
    }
    public boolean esAnterior(Fecha f) {
        boolean resultado = false;
        if (f != null){
            if (anio < f.obtenerAnio()) resultado = true;
            else {
                if (mismoAnio(f)) {
                    if (mes < f.obtenerMes()) {
                        resultado = true;
                    }
                    else {
                        if (mes == f.obtenerMes() && dia < f.obtenerDia()) resultado = true;
                    }
                }
            }
        }
        return resultado;
    }
    public String toString() {
        return "{Dia: " + dia + ", Mes: " + mes + ", Anio: " + anio + "}";
    }
}

