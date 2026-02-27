# Prompt utilizado con ChatGPT para generar el código QuickSort – Mediana de Tres

## Contexto del proyecto

Implementación comparativa del algoritmo QuickSort en Java usando la estrategia de
**pivote por Mediana de Tres**, comparada con el QuickSort clásico del ejercicio anterior.

---

## Prompt utilizado

```
En el algoritmo QuickSort, una alternativa al pivote clásico (último elemento)
es seleccionar el pivote en base a la MEDIANA DE TRES. Investiga esta técnica y
genera un archivo Java completo llamado QuickSortMediana.java con los siguientes
requisitos:

1. Explicar en comentarios qué es la estrategia "Median-of-Three":
   - Cómo selecciona la mediana entre arr[low], arr[mid] y arr[high]
   - Cuál es su ventaja sobre el pivote clásico y el pivote central simple
   - Por qué elimina el peor caso en arreglos ya ordenados o invertidos
   - Mencionar que es la base del algoritmo Introsort (STL de C++)

2. Implementar los cuatro algoritmos siguientes:
   a) quickSortClasico(int[] arr, int low, int high)
   b) quickSortCentro(int[] arr, int low, int high)
   c) quickSortMediana(int[] arr, int low, int high) con Hoare + inserción para n<10
   d) Arrays.sort de Java como referencia

3. Incluir generadores: generarAleatorio(n), generarOrdenado(n),
   generarInverso(n), generarIguales(n)

4. En main, medir tiempos en ms para escenarios Aleatorio/Ordenado/Inverso/Iguales
   con N = 1000, 5000, 10000, 50000, 100000. Capturar StackOverflowError y
   mostrar "SO". Mostrar tabla con columnas:
   Escenario | N | Clásico(ms) | Centro(ms) | Mediana3(ms) | Java(ms)

5. Verificar corrección con un arreglo de ejemplo pequeño.
```

---

## ¿Qué es la Mediana de Tres?

La **Mediana de Tres** (Median-of-Three) fue descrita por Robert Sedgewick (1978).
Evalúa los valores en `arr[low]`, `arr[mid]` y `arr[high]` y usa su mediana como pivote:

1. Ordenar los tres candidatos: `arr[low] <= arr[mid] <= arr[high]`
2. Mover la mediana a `high-1` como pivote
3. Ejecutar partición de Hoare en `[low+1 ... high-2]`

La mediana de tres **nunca puede ser el mínimo ni el máximo** de los candidatos,
lo que garantiza que siempre haya elementos a ambos lados del pivote.

---

## Diferencias importantes encontradas

| Situación | Clásico | Mediana-3 |
|---|---|---|
| Arreglo aleatorio | O(n log n) | O(n log n) ~15% más rápido |
| Arreglo ordenado | **O(n²) → StackOverflow N>=50K** | O(n log n) normal |
| Arreglo inverso  | **O(n²) → StackOverflow N>=50K** | O(n log n) normal |
| Todos iguales    | **O(n²) → StackOverflow N>=50K** | O(n log n) normal |

La diferencia más importante es la **eliminación del peor caso** en arreglos
ordenados, inversos y con valores iguales, donde el clásico falla completamente.

---

## Archivos del repositorio

| Archivo | Contenido |
|---|---|
| `QuickSortMediana.java` | Implementación con 4 estrategias, pruebas y medición |
| `QuickSort_Comparativa.pdf` | Gráficas comparativas por escenario + análisis |
| `PROMPT.md` | Este archivo – prompt y análisis de diferencias |
