    public static boolean evaluarResultado(int numero, char tipo) {
        if (numero == 0) return false;


        if (tipo == 'P') return numero % 2 == 0;
        if (tipo == 'I') return numero % 2 != 0;
        if (tipo == 'R') return esRojo(numero);


        return !esRojo(numero);
    }

    /**
     * Determina si un número corresponde a color rojo.
     */
    public static boolean esRojo(int n) {

        for (int rojo : numerosRojos) {

            if (n == rojo) return true;
        }

        return false;
    }