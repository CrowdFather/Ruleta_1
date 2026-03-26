    public static void iniciarRonda(Scanner in) {
        if (historialSize >= MAX_HISTORIAL) {
            System.out.println("Historial lleno. No se pueden jugar más rondas.");
            return;
        }
        char tipo = leerTipoApuesta(in);
        System.out.print("Ingrese monto a apostar: ");
        int apuesta = in.nextInt();

        int numero = girarRuleta();
        boolean acierto = evaluarResultado(numero, tipo);
        registrarResultado(numero, apuesta, acierto);
        mostrarResultado(numero, tipo, apuesta, acierto);

    }

    /**
     * Permite al usuario seleccionar el tipo de apuesta (R/N/P/I).
     * @param in Scanner para entrada por consola.



     * @return el tipo de apuesta elegido.
     */
    public static char leerTipoApuesta(Scanner in) {
        System.out.print("Apuesta (P=Par, I=Impar, R=Rojo, N=Negro): ");
        return in.next().toUpperCase().charAt(0);
    }

    /**
     * Simula el giro de la ruleta generando un número aleatorio de 0 a 36.
     * @return número de la ruleta.
     */
    public static int girarRuleta() {
        // rng.nextInt(37) genera un número en el rango [0, 36] (excluye el 37)
        return rng.nextInt(37);
    }


    


