class ConsumoEdificio {
    // Atributos de instancia
    private MedicionServicios [] consumoXpiso;

    // SERVICIOS
    // Constructor
    public ConsumoEdificio(int pisos) {
        // Requiere pisos mayor a 1
        consumoXpiso = new MedicionServicios[pisos];
    }

    // Metodos
    // Comandos
    public boolean registrarConsumo(MedicionServicios m, int p) {
        // necesitas que el lugar sea null, o si ya hay un consumo lo reemplaza??
        boolean resultado = false;
        int conversion = p - 1;
        if (conversion >= 0 && conversion < consumoXpiso.length) { 
            consumoXpiso[conversion] = m;
            resultado = true;
        }
        return resultado;
    }
    public boolean eliminarConsumo(int p) {
        boolean resultado = false;
        int conversion = p - 1;
        if (conversion >= 0 && conversion < consumoXpiso.length) {
            consumoXpiso[conversion] = null;
            resultado = true;
        }
        return resultado;
    }
    public void eliminarCeros() {
        for (int i = 0; i < consumoXpiso.length; i++) {
            MedicionServicios servicios = consumoXpiso[i];
            if (servicios != null) {
                int contador = 0;
                if (servicios.obtenerAgua() == 0) contador++;
                if (servicios.obtenerGas() == 0) contador++;
                if (servicios.obtenerElectricidad() == 0) contador++;

                if (contador >= 2) consumoXpiso[i] = null;
            }
        }
    }

    // Consultas
    public int cantPosiciones() {
        return consumoXpiso.length;
    }
    public int cantRegistrosConsumo() {
        int contador = 0;
        for (int i = 0; i < consumoXpiso.length; i++) {
            if (consumoXpiso[i] != null) contador++;
        }
        return contador;
    }
    public MedicionServicios obtenerMedicionServicios(int p) {
        // Requiere p valido. 
        // Si es null se devuelve igual?
        int conversion = p -1;
        return consumoXpiso[conversion];
    }
    public boolean hayMayorConsumo(int c) {
        boolean mayorAc = false;
        for (int i = 0; !mayorAc && (i < consumoXpiso.length); i++) {
            if ((consumoXpiso[i] != null) && (consumoXpiso[i].costoServicios() > c)) mayorAc = true;
        }
        return mayorAc;
    }
    public int cuantasMayores(int c) {
        int contador = 0;
        for (int i = 0; i < consumoXpiso.length; i++) {
            if ((consumoXpiso[i] != null) && (consumoXpiso[i].costoServicios() > c)) contador++;
        }
        return contador;
    }
    public int primerPisoMayor(int c) {
        int primerPiso = -1;
        for (int i = 0; (primerPiso == -1) && (i < consumoXpiso.length); i++) {
            if ((consumoXpiso[i] != null) && (consumoXpiso[i].costoServicios() > c)) primerPiso = i + 1;
        }
        return primerPiso;
    }
    public int ultimoPisoMayor(int c) {
        int ultimoPiso = -1;
        for (int i = consumoXpiso.length - 1; (ultimoPiso == -1) && (i >= 0); i--) {
            if ((consumoXpiso[i] != null) && (consumoXpiso[i].costoServicios() > c)) ultimoPiso = i + 1;
        }
        return ultimoPiso;
    }
    public boolean nMayores(int c, int n) { // exactamente o al menos?
        int contador = 0;
        if (n <= consumoXpiso.length) {
            for (int i = 0; (contador < n) && (i < consumoXpiso.length); i++) {
                if ((consumoXpiso[i] != null) && (consumoXpiso[i].costoServicios() > c)) contador++;
            }
        }
        return contador >= n;
    }
    public boolean todosMayores(int c) {
        boolean mayores = true;
        for (int i = 0; mayores && (i < consumoXpiso.length); i++) {
            if (((consumoXpiso[i] != null) && (consumoXpiso[i].costoServicios() <= c)) || (consumoXpiso[i] == null)) mayores = false;
        }
        return mayores;
    }
    public boolean todosMayores(MedicionServicios m) {
        // Requiere m ligada.
        boolean mayores = true;
        int ligados = 0;
        for (int i = 0; mayores && (i < consumoXpiso.length); i++) {
            if (consumoXpiso[i] != null) {
                ligados++;
                if ((consumoXpiso[i].obtenerAgua() <= m.obtenerAgua()) || (consumoXpiso[i].obtenerGas() <= m.obtenerGas()) || (consumoXpiso[i].obtenerElectricidad() <= m.obtenerElectricidad())) mayores = false;
            }

        }
        return mayores && (ligados > 0);
    }
}
