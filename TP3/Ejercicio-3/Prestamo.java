class Prestamo {
    // Atributos de instancia
    private Libro libro;
    private String socio;
    private Fecha fechaPrestamo;
    private Fecha fechaDevuelto;
    private boolean devuelto;

    // SERVICIOS
    // Constructor
    public Prestamo(Libro l, Fecha fp, Fecha fd, String s) {
        // Requiere l, fp, fd y s ligados.
        libro = l;
        fechaPrestamo = fp;
        fechaDevuelto = fd;
        socio = s;
        devuelto = false;
    }
    public Libro obtenerLibro() {
        return libro;
    }
    public Fecha obtenerFechaPrestamo() {
        return fechaPrestamo;
    }
    public Fecha obtenerFechaDevolucion() {
        return fechaDevuelto;
    }
    public boolean estaDevuelto() {
        return devuelto;
    }
    public String obtenerSocio() {
        return socio;
    }
    public boolean estaAtrasado(Fecha hoy) {
        // Aca debo verificar que hoy este ligado??
        return hoy != null && !devuelto && fechaDevuelto.esAnterior(hoy);
    }
    public Prestamo masAntiguo(Prestamo p) {
        Prestamo antiguo = this;
        if (p != null){
            if (fechaPrestamo.equals(p.obtenerFechaPrestamo())) antiguo = p; // Si son iguales, el mas antiguo sera cualquiera.
            else {
                if (fechaPrestamo.esAnterior(p.obtenerFechaPrestamo())) antiguo = this;
                else antiguo = p;
            }
        }
        return antiguo;
    }
    public boolean equals(Prestamo p) {
        return (p != null) && (libro.equals(p.obtenerLibro())) && (socio == p.obtenerSocio()) && (fechaPrestamo.equals(p.obtenerFechaPrestamo())) && (fechaDevuelto.equals(p.obtenerFechaDevolucion())) && (devuelto == p.estaDevuelto());
    }
    public String toString() {
        return "{ Libro: { " + libro.toString() + " }, " + "Socio: " + socio.toString() + ", Fecha prestamo: " + fechaPrestamo.toString() + ", Fecha devolucion: " + fechaDevuelto.toString() + ", Devuelto : " + devuelto + " }"; 
    }
}
