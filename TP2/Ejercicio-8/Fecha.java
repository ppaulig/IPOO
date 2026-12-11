
public class Fecha {
    // Atributos de instancia
    private int dia;
    private int mes;
    private int anio;

    // SERVICIOS
    // Constructor
    public Fecha(int d, int m, int a) {
        dia = d;
        mes = m;
        anio = a;
    }

    // Comandos
    public void establecerDia(int d) {
        dia = d;
    }
    public void establecerMes (int m) {
        mes = m;
    }
    public void establecerAnio(int a) {
        anio = a;
    }
    // Consultas
    // esAnterior y equals requieren f ligada.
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
        if ((((anio % 4) == 0) && ((anio % 100) != 0)) || ((anio % 400) == 0)) return true;
        else return false;
    }
    public boolean esAnterior(Fecha f) {
        boolean anterior;
        if (anio < f.obtenerAnio()) anterior = true;
        else{
            if (anio > f.obtenerAnio()) anterior = false;
            else {
                // Si es el mismo año comparamos el mes.
                if (mes < f.obtenerMes()) anterior = true;
                else{
                    if (mes > f.obtenerMes()) anterior = false;
                    else {
                        // Si el año y mes son iguales comparamos el día.
                        if (dia < f.obtenerDia()) anterior = true;
                        else anterior = false; 
                    }
                } 
            }
        }
        return anterior;
    }
    public boolean mismoAnio(Fecha f) {
        if ((f != null) && (anio == f.obtenerAnio())) return true;
        else return false;
    }
    public boolean equals(Fecha f) {
        return ((dia == f.obtenerDia()) && (mes == f.obtenerMes()) && (anio == f.obtenerAnio()));
    }
    public String toString() {
        return "[Día: " + dia + ", Mes: " + mes + ", Año: " + anio + "]";
    }

}
