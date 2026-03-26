import java.util.Random;
import java.util.Scanner;

public class Ruleta {

    // Constante que define el límite máximo de rondas que se pueden guardar en el historial
    public static final int MAX_HISTORIAL = 100;

    // Arreglos paralelos para almacenar el estado de cada ronda de juego
    public static int[] historialNumeros = new int[MAX_HISTORIAL];
    public static int[] historialApuestas = new int[MAX_HISTORIAL];
    public static boolean[] historialAciertos = new boolean[MAX_HISTORIAL];

    // Contador que lleva el registro de cuántas rondas se han jugado realmente
    public static int historialSize = 0;

    // Objeto Random para generar los números aleatorios de la ruleta
    public static Random rng = new Random();

    // Arreglo constante con los números que se consideran "rojos" en la ruleta tradicional
    public static int[] numerosRojos =
            {1,3,5,7,9,12,14,16,18,19,21,23,25,27,30,32,34,36};

    /**
     * Método principal: inicia el programa llamando al menú.
     */
    public static void main(String[] args) {
        // El punto de entrada simplemente delega el control al ciclo del menú
        menu();
    }

    /**
     * Controla el flujo principal del programa mostrando un menú en consola.
     */
    public static void menu() {
        // Inicializamos el Scanner aquí para usarlo en todo el flujo del menú
        Scanner in = new Scanner(System.in);
        int opcion;

        // Bucle do-while para asegurar que el menú se muestre al menos una vez
        do {
            mostrarMenu();           // Despliega las opciones visuales
            opcion = leerOpcion(in); // Captura la decisión del usuario
            ejecutarOpcion(opcion, in); // Procesa la decisión tomada
            // El bucle termina cuando el usuario elige la opción 3 (Salir)
        } while (opcion != 3);
    }

    /**
     * Muestra en consola las opciones disponibles del menú.
     */
    public static void mostrarMenu() {
        // Impresiones simples en consola para formar la interfaz de usuario
        System.out.println("\n--- Casino Black Cat : Ruleta ---");
        System.out.println("1. Iniciar una ronda de ruleta");
        System.out.println("2. Ver estadísticas");
        System.out.println("3. Salir");
        System.out.print("Seleccione una opción: ");
    }

    /**
     * Lee la opción elegida por el usuario desde teclado.
     */
    public static int leerOpcion(Scanner in) {
        // Lee y retorna un número entero introducido por el usuario
        return in.nextInt();
    }

    /**
     * Ejecuta la acción correspondiente a la opción del menú.
     */
    public static void ejecutarOpcion(int opcion, Scanner in) {
        // Estructura de control if-else para enrutar el flujo del programa
        if (opcion == 1) {
            iniciarRonda(in); // Va a la lógica del juego
        } else if (opcion == 2) {
            mostrarEstadisticas(); // Va a la vista de resultados
        } else if (opcion != 3) {
            // Manejo básico de errores para entradas numéricas fuera de rango
            System.out.println("Opción no válida.");
        }
    }

    /**
     * Inicia una ronda de la ruleta: leer apuesta, girar, evaluar y mostrar.
     */
    public static void iniciarRonda(Scanner in) {
        // Verificación de seguridad: evita un IndexOutOfBoundsException si se llena el historial
        if (historialSize >= MAX_HISTORIAL) {
            System.out.println("Historial lleno. No se pueden jugar más rondas.");
            return; // Sale del método prematuramente
        }

        // Secuencia lógica de una ronda de juego
        char tipo = leerTipoApuesta(in);          // 1. Pregunta a qué apostar
        System.out.print("Ingrese monto a apostar: ");
        int apuesta = in.nextInt();               // 2. Pregunta cuánto apostar

        int numero = girarRuleta();               // 3. Genera el número ganador (0-36)
        boolean acierto = evaluarResultado(numero, tipo); // 4. Comprueba si el jugador ganó

        registrarResultado(numero, apuesta, acierto); // 5. Guarda los datos en los arreglos
        mostrarResultado(numero, tipo, apuesta, acierto); // 6. Muestra el feedback al usuario
    }

    /**
     * Permite al usuario seleccionar el tipo de apuesta (R/N/P/I).
     */
    public static char leerTipoApuesta(Scanner in) {
        System.out.print("Apuesta (P=Par, I=Impar, R=Rojo, N=Negro): ");
        // Lee el string introducido, lo convierte a mayúsculas para evitar problemas
        // con minúsculas (p, i, r, n) y extrae solo el primer carácter
        return in.next().toUpperCase().charAt(0);
    }

    /**
     * Simula el giro de la ruleta generando un número aleatorio de 0 a 36.
     */
    public static int girarRuleta() {
        // rng.nextInt(37) genera un número en el rango [0, 36] (excluye el 37)
        return rng.nextInt(37);
    }

    /**
     * Evalúa si la apuesta realizada por el jugador fue acertada.
     */
    public static boolean evaluarResultado(int numero, char tipo) {
        if (numero == 0) return false; // El 0 suele perder en apuestas simples (como par/impar o colores)

        // Evalúa según el carácter introducido por el usuario
        if (tipo == 'P') return numero % 2 == 0; // Es par si el residuo de dividir por 2 es 0
        if (tipo == 'I') return numero % 2 != 0; // Es impar si el residuo de dividir por 2 NO es 0
        if (tipo == 'R') return esRojo(numero);  // Llama al método auxiliar para verificar el color

        // Si no es Par, Impar ni Rojo, se asume que apostó a Negro ('N')
        return !esRojo(numero); // Es negro si NO es rojo
    }

    /**
     * Determina si un número corresponde a color rojo.
     */
    public static boolean esRojo(int n) {
        // Recorre el arreglo constante de números rojos usando un for-each
        for (int rojo : numerosRojos) {
            // Si el número evaluado coincide con alguno del arreglo, es rojo
            if (n == rojo) return true;
        }
        // Si termina de revisar todo el arreglo y no hubo coincidencia, no es rojo
        return false;
    }

    /**
     * Registra los resultados de la ronda en los arreglos de historial.
     */
    public static void registrarResultado(int numero, int apuesta, boolean acierto) {
        // Usa historialSize como índice para guardar los datos en la posición actual
        // Como los arreglos son paralelos, el mismo índice correlaciona los datos de una ronda
        historialNumeros[historialSize] = numero;
        historialApuestas[historialSize] = apuesta;
        historialAciertos[historialSize] = acierto;

        // Incrementa el contador para que la próxima ronda se guarde en la siguiente posición
        historialSize++;
    }

    /**
     * Muestra en consola el resultado de la ronda.
     */
    public static void mostrarResultado(int num, char tipo, int monto, boolean acierto) {
        System.out.println("El número ganador es: " + num);
        // Da retroalimentación dependiendo de si la variable booleana 'acierto' es true o false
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
        // Variables locales para acumular los totales
        int apostado = 0, aciertos = 0, balance = 0;

        // Recorre los arreglos de historial solo hasta el número de rondas jugadas (historialSize)
        for (int i = 0; i < historialSize; i++) {
            apostado += historialApuestas[i]; // Suma todas las apuestas realizadas

            // Usando un operador ternario: si historialAciertos[i] es true, suma 1, si no, suma 0
            aciertos += historialAciertos[i] ? 1 : 0;

            // Si ganó, suma la apuesta al balance; si perdió, la resta
            balance += historialAciertos[i] ? historialApuestas[i] : -historialApuestas[i];
        }

        // Imprime el reporte final con los datos calculados
        System.out.println("\n-- Estadísticas --\nRondas: " + historialSize);
        System.out.println("Total apostado: " + apostado + "\nAciertos: " + aciertos);

        // Calcula el porcentaje de aciertos. Se verifica historialSize > 0 para evitar división por cero.
        // Se multiplica por 100.0 para forzar un resultado decimal (double) antes de la división.
        System.out.println("% de acierto: " + (historialSize > 0 ? (aciertos * 100.0 / historialSize) : 0) + "%");
        System.out.println("Balance neto: " + balance);
    }
}