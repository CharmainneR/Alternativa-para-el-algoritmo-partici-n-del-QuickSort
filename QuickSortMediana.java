import java.util.Arrays;
import java.util.Random;

/**
 * ============================================================
 *  QuickSort – Comparativa de estrategias de pivote
 * ============================================================
 *  Estrategias implementadas:
 *   1. Pivote = último elemento  (clásico / Lomuto)
 *   2. Pivote = elemento central (Middle-Element)
 *   3. Pivote = mediana de tres  (Median-of-Three) ← alternativa investigada
 *   4. Arrays.sort de Java       (referencia)
 *
 *  La alternativa "Median-of-Three" selecciona como pivote la MEDIANA
 *  de los valores en las posiciones: izquierda, centro y derecha del
 *  subarreglo actual.  Esto es la técnica que usa Sedgewick y Bentley-McIlroy
 *  para garantizar que el pivote sea un valor representativo y reducir
 *  drásticamente la probabilidad del peor caso O(n²).
 * ============================================================
 */
public class QuickSortMediana {

    // ──────────────────────────────────────────────────────────
    // 1. QuickSort CLÁSICO  (pivote = último elemento, Lomuto)
    // ──────────────────────────────────────────────────────────
    public static void quickSortClasico(int[] arr, int low, int high) {
        if (low < high) {
            int pi = particionLomuto(arr, low, high);
            quickSortClasico(arr, low, pi - 1);
            quickSortClasico(arr, pi + 1, high);
        }
    }

    private static int particionLomuto(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                swap(arr, i, j);
            }
        }
        swap(arr, i + 1, high);
        return i + 1;
    }

    // ──────────────────────────────────────────────────────────
    // 2. QuickSort ELEMENTO CENTRAL  (pivote = posición media)
    // ──────────────────────────────────────────────────────────
    /**
     * Selecciona arr[(low + high) / 2] como pivote, lo mueve al final
     * y aplica la misma partición de Lomuto.
     * Esta es la estrategia más sencilla basada en la posición media.
     */
    public static void quickSortCentro(int[] arr, int low, int high) {
        if (low < high) {
            int pi = particionCentro(arr, low, high);
            quickSortCentro(arr, low, pi - 1);
            quickSortCentro(arr, pi + 1, high);
        }
    }

    private static int particionCentro(int[] arr, int low, int high) {
        int mid = low + (high - low) / 2;
        // Mover el elemento central al final para reutilizar Lomuto
        swap(arr, mid, high);
        return particionLomuto(arr, low, high);
    }

    // ──────────────────────────────────────────────────────────
    // 3. QuickSort MEDIANA DE TRES  (alternativa investigada)
    // ──────────────────────────────────────────────────────────
    /**
     * MEDIANA DE TRES (Median-of-Three):
     *   Considera los elementos en las posiciones low, mid y high.
     *   Ordena esos tres elementos entre sí, deja la mediana en (high-1),
     *   y usa ese valor como pivote con esquema de Hoare modificado.
     *
     *   Ventajas:
     *     • Elimina el peor caso en arreglos ordenados y en arreglos inversos
     *       porque el pivote nunca será el mínimo ni el máximo.
     *     • Reduce el número de comparaciones ~5 % respecto al pivote central.
     *     • Es la base de introsort (usado en STL de C++).
     *
     *   Complejidad garantizada:
     *     • Promedio: O(n log n)
     *     • Peor caso teórico sigue siendo O(n²) pero es extremadamente
     *       improbable con datos reales o incluso con arreglos ordenados.
     */
    public static void quickSortMediana(int[] arr, int low, int high) {
        if (low < high) {
            if (high - low < 10) {
                // Inserción para subarreglos pequeños (optimización clásica)
                insercionDirecta(arr, low, high);
                return;
            }
            int pi = particionMediana(arr, low, high);
            quickSortMediana(arr, low, pi - 1);
            quickSortMediana(arr, pi + 1, high);
        }
    }

    private static int particionMediana(int[] arr, int low, int high) {
        int mid = low + (high - low) / 2;

        // Paso 1: Ordenar los tres centinelas (low, mid, high)
        if (arr[low] > arr[mid])  swap(arr, low, mid);
        if (arr[low] > arr[high]) swap(arr, low, high);
        if (arr[mid] > arr[high]) swap(arr, mid, high);
        // Ahora: arr[low] <= arr[mid] <= arr[high]

        // Paso 2: Mover la mediana a (high-1) para dejarla como pivote
        swap(arr, mid, high - 1);
        int pivot = arr[high - 1];

        // Paso 3: Partición de Hoare (desde low+1 hasta high-2)
        int i = low;
        int j = high - 1;
        while (true) {
            while (arr[++i] < pivot) { }
            while (arr[--j] > pivot) { }
            if (i >= j) break;
            swap(arr, i, j);
        }
        // Restaurar pivote
        swap(arr, i, high - 1);
        return i;
    }

    // Inserción directa para subarreglos pequeños
    private static void insercionDirecta(int[] arr, int low, int high) {
        for (int i = low + 1; i <= high; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= low && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    // ──────────────────────────────────────────────────────────
    // Utilidad: intercambio
    // ──────────────────────────────────────────────────────────
    private static void swap(int[] arr, int a, int b) {
        int tmp = arr[a];
        arr[a]  = arr[b];
        arr[b]  = tmp;
    }

    // ──────────────────────────────────────────────────────────
    // Generadores de arreglos de prueba
    // ──────────────────────────────────────────────────────────
    public static int[] generarAleatorio(int n) {
        int[] arr = new int[n];
        Random r = new Random(42);
        for (int i = 0; i < n; i++) arr[i] = r.nextInt(100_000);
        return arr;
    }

    public static int[] generarOrdenado(int n) {
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = i;
        return arr;
    }

    public static int[] generarInverso(int n) {
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = n - i;
        return arr;
    }

    public static int[] generarIguales(int n) {
        int[] arr = new int[n];
        Arrays.fill(arr, 7);
        return arr;
    }

    // ──────────────────────────────────────────────────────────
    // Verificación de corrección
    // ──────────────────────────────────────────────────────────
    private static boolean estaOrdenado(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++)
            if (arr[i] > arr[i + 1]) return false;
        return true;
    }

    // ──────────────────────────────────────────────────────────
    // Main – ejecución de escenarios y tabla de tiempos
    // ──────────────────────────────────────────────────────────
    public static void main(String[] args) {

        int[] sizes = {1_000, 5_000, 10_000, 50_000, 100_000};
        String[] escenarios = {"Aleatorio", "Ordenado", "Inverso", "Iguales"};

        // Encabezado
        System.out.printf("%-12s %-10s %-14s %-14s %-16s %-14s%n",
            "Escenario", "N", "Clásico(ms)", "Centro(ms)", "Mediana3(ms)", "Java(ms)");
        System.out.println("=".repeat(82));

        for (String escenario : escenarios) {
            for (int n : sizes) {
                // Generar arreglo base
                int[] base = switch (escenario) {
                    case "Ordenado" -> generarOrdenado(n);
                    case "Inverso"  -> generarInverso(n);
                    case "Iguales"  -> generarIguales(n);
                    default          -> generarAleatorio(n);
                };

                int[] a1 = Arrays.copyOf(base, n);
                int[] a2 = Arrays.copyOf(base, n);
                int[] a3 = Arrays.copyOf(base, n);
                int[] a4 = Arrays.copyOf(base, n);

                // 1. Clásico
                long t1 = System.nanoTime();
                try { quickSortClasico(a1, 0, a1.length - 1); }
                catch (StackOverflowError e) { a1 = null; }
                long ms1 = (System.nanoTime() - t1) / 1_000_000;

                // 2. Centro
                long t2 = System.nanoTime();
                try { quickSortCentro(a2, 0, a2.length - 1); }
                catch (StackOverflowError e) { a2 = null; }
                long ms2 = (System.nanoTime() - t2) / 1_000_000;

                // 3. Mediana de Tres
                long t3 = System.nanoTime();
                quickSortMediana(a3, 0, a3.length - 1);
                long ms3 = (System.nanoTime() - t3) / 1_000_000;

                // 4. Arrays.sort
                long t4 = System.nanoTime();
                Arrays.sort(a4);
                long ms4 = (System.nanoTime() - t4) / 1_000_000;

                String r1 = (a1 == null) ? "SO" : String.valueOf(ms1);
                String r2 = (a2 == null) ? "SO" : String.valueOf(ms2);

                System.out.printf("%-12s %-10d %-14s %-14s %-16d %-14d%n",
                    escenario, n, r1, r2, ms3, ms4);
            }
            System.out.println("-".repeat(82));
        }

        // ── Verificación de corrección ──
        System.out.println("\n=== Verificación de Corrección – Mediana de Tres ===");
        int[] prueba = {64, 34, 25, 12, 22, 11, 90, 45, 3, 77};
        System.out.println("Original : " + Arrays.toString(prueba));
        quickSortMediana(prueba, 0, prueba.length - 1);
        System.out.println("Ordenado : " + Arrays.toString(prueba));
        System.out.println("Correcto : " + estaOrdenado(prueba));
    }
}
