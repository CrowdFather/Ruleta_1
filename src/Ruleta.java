/**
 * Registra los resultados de la ronda en los arreglos de historial.
 */
public static void registrarResultado(int numero, int apuesta, boolean acierto) {

    historialNumeros[historialSize] = numero;
    historialApuestas[historialSize] = apuesta;
    historialAciertos[historialSize] = acierto;


    historialSize++;
}

/**
 * Muestra en consola el resultado de la ronda.
 */
public static void mostrarResultado(int num, char tipo, int monto, boolean acierto) {
    System.out.println("El número ganador es: " + num);
    if (acierto) {
        System.out.println("¡Ganaste! Obteniendo: +" + monto);
    } else {
        System.out.println("Perdiste. Perdiendo: -" + monto);
    }
}

/**
 * Muestra estadísticas generales de todas las rondas jugadas.
 */
public static void mostrarEstadisticas() {
    int apostado = 0, aciertos = 0, balance = 0;

    for (int i = 0; i < historialSize; i++) {
        apostado += historialApuestas[i];

        aciertos += historialAciertos[i] ? 1 : 0;

        balance += historialAciertos[i] ? historialApuestas[i] : -historialApuestas[i];
    }


    System.out.println("\n-- Estadísticas --\nRondas: " + historialSize);
    System.out.println("Total apostado: " + apostado + "\nAciertos: " + aciertos);
    System.out.println("% de acierto: " + (historialSize > 0 ? (aciertos * 100.0 / historialSize) : 0) + "%");
    System.out.println("Balance neto: " + balance);
}
}