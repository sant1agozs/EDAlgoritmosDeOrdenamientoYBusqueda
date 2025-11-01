import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintStream;

public class Main {
    static BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
    static PrintStream out = System.out;

    public static void main(String[] args) throws Exception {
        String[] arregloPalabras = null;
        boolean arregloCreado = false;
        int opcionMenu;

        do {
            out.println("\n===== MENÚ PRINCIPAL =====");
            out.println("1. Crear y llenar arreglo de palabras");
            out.println("2. Ordenar arreglo (Selección, Inserción, Burbuja, Mezcla, Rápido)");
            out.println("3. Buscar palabra (Búsqueda binaria)");
            out.println("4. Mostrar arreglo actual");
            out.println("5. Salir");
            out.print("Seleccione una opción: ");
            opcionMenu = Integer.parseInt(in.readLine());

            switch (opcionMenu) {
                case 1:
                    out.print("Ingrese el tamaño del arreglo: ");
                    int tamano = Integer.parseInt(in.readLine());
                    arregloPalabras = new String[tamano];
                    for (int i = 0; i < tamano; i++) {
                        out.print("Palabra #" + (i + 1) + ": ");
                        arregloPalabras[i] = in.readLine();
                    }
                    arregloCreado = true;
                    out.println("Arreglo creado correctamente.");
                    break;

                case 2:
                    if (!arregloCreado) {
                        out.println("Primero debe crear el arreglo (opción 1).");
                        break;
                    }
                    out.println("\n=== MÉTODOS DE ORDENAMIENTO ===");
                    out.println("1. Selección");
                    out.println("2. Inserción");
                    out.println("3. Burbuja");
                    out.println("4. Mezcla (Merge Sort)");
                    out.println("5. Rápido (Quick Sort)");
                    out.print("Seleccione el método: ");
                    int metodo = Integer.parseInt(in.readLine());

                    switch (metodo) {
                        case 1:
                            ordenarSeleccion(arregloPalabras);
                            break;
                        case 2:
                            ordenarInsercion(arregloPalabras);
                            break;
                        case 3:
                            ordenarBurbuja(arregloPalabras);
                            break;
                        case 4:
                            ordenarMezcla(arregloPalabras, 0, arregloPalabras.length - 1);
                            break;
                        case 5:
                            ordenarRapido(arregloPalabras, 0, arregloPalabras.length - 1);
                            break;
                        default:
                            out.println("Opción inválida.");
                    }
                    out.println("Arreglo ordenado correctamente.");
                    break;

                case 3:
                    if (!arregloCreado) {
                        out.println("Debe crear y ordenar el arreglo primero.");
                        break;
                    }
                    out.print("Ingrese la palabra a buscar: ");
                    String palabraBuscada = in.readLine();
                    int posicion = busquedaBinaria(arregloPalabras, palabraBuscada);
                    if (posicion == -1)
                        out.println("Palabra no encontrada.");
                    else
                        out.println("Palabra encontrada en la posición " + (posicion+1));
                    break;

                case 4:
                    if (!arregloCreado) {
                        out.println("No hay arreglo cargado.");
                    } else {
                        out.println("\n=== CONTENIDO DEL ARREGLO ===");
                        for (String palabra : arregloPalabras) {
                            out.println(palabra);
                        }
                    }
                    break;

                case 5:
                    out.println("Saliendo del programa...");
                    break;

                default:
                    out.println("Opción inválida.");
            }
        } while (opcionMenu != 5);
    }

    // ---------- ALGORITMOS DE ORDENAMIENTO ----------

    // SELECCIÓN - O(n²)
    public static void ordenarSeleccion(String[] arreglo) {
        for (int i = 0; i < arreglo.length - 1; i++) {
            int indiceMinimo = i;
            for (int j = i + 1; j < arreglo.length; j++) {
                if (arreglo[j].compareToIgnoreCase(arreglo[indiceMinimo]) < 0) {
                    indiceMinimo = j;
                }
            }
            String temporal = arreglo[indiceMinimo];
            arreglo[indiceMinimo] = arreglo[i];
            arreglo[i] = temporal;
        }
    }

    // INSERCIÓN - O(n²)
    public static void ordenarInsercion(String[] arreglo) {
        for (int i = 1; i < arreglo.length; i++) {
            String valorActual = arreglo[i];
            int j = i - 1;
            while (j >= 0 && arreglo[j].compareToIgnoreCase(valorActual) > 0) {
                arreglo[j + 1] = arreglo[j];
                j--;
            }
            arreglo[j + 1] = valorActual;
        }
    }

    // BURBUJA - O(n²)
    public static void ordenarBurbuja(String[] arreglo) {
        for (int i = 0; i < arreglo.length - 1; i++) {
            for (int j = 0; j < arreglo.length - i - 1; j++) {
                if (arreglo[j].compareToIgnoreCase(arreglo[j + 1]) > 0) {
                    String temporal = arreglo[j];
                    arreglo[j] = arreglo[j + 1];
                    arreglo[j + 1] = temporal;
                }
            }
        }
    }

    // MEZCLA (MERGE SORT) - O(n log n)
    public static void ordenarMezcla(String[] arreglo, int izquierda, int derecha) {
        if (izquierda < derecha) {
            int medio = (izquierda + derecha) / 2;
            ordenarMezcla(arreglo, izquierda, medio);
            ordenarMezcla(arreglo, medio + 1, derecha);
            combinarSubarreglos(arreglo, izquierda, medio, derecha);
        }
    }

    private static void combinarSubarreglos(String[] arreglo, int izquierda, int medio, int derecha) {
        int tamanoIzquierda = medio - izquierda + 1;
        int tamanoDerecha = derecha - medio;

        String[] subIzquierda = new String[tamanoIzquierda];
        String[] subDerecha = new String[tamanoDerecha];

        for (int i = 0; i < tamanoIzquierda; i++) subIzquierda[i] = arreglo[izquierda + i];
        for (int j = 0; j < tamanoDerecha; j++) subDerecha[j] = arreglo[medio + 1 + j];

        int i = 0, j = 0, k = izquierda;
        while (i < tamanoIzquierda && j < tamanoDerecha) {
            if (subIzquierda[i].compareToIgnoreCase(subDerecha[j]) <= 0) {
                arreglo[k] = subIzquierda[i];
                i++;
            } else {
                arreglo[k] = subDerecha[j];
                j++;
            }
            k++;
        }
        while (i < tamanoIzquierda) arreglo[k++] = subIzquierda[i++];
        while (j < tamanoDerecha) arreglo[k++] = subDerecha[j++];
    }

    // RÁPIDO (QUICK SORT) - O(n log n)
    public static void ordenarRapido(String[] arreglo, int inicio, int fin) {
        if (inicio < fin) {
            int indicePivote = dividirArreglo(arreglo, inicio, fin);
            ordenarRapido(arreglo, inicio, indicePivote - 1);
            ordenarRapido(arreglo, indicePivote + 1, fin);
        }
    }

    private static int dividirArreglo(String[] arreglo, int inicio, int fin) {
        String pivote = arreglo[fin];
        int indiceMenor = inicio - 1;
        for (int i = inicio; i < fin; i++) {
            if (arreglo[i].compareToIgnoreCase(pivote) <= 0) {
                indiceMenor++;
                String temporal = arreglo[indiceMenor];
                arreglo[indiceMenor] = arreglo[i];
                arreglo[i] = temporal;
            }
        }
        String temporal = arreglo[indiceMenor + 1];
        arreglo[indiceMenor + 1] = arreglo[fin];
        arreglo[fin] = temporal;
        return indiceMenor + 1;
    }

    // ---------- BÚSQUEDA BINARIA - O(log n) ----------
    public static int busquedaBinaria(String[] arreglo, String palabraBuscada) {
        int indiceIzquierdo = 0;
        int indiceDerecho = arreglo.length - 1;

        while (indiceIzquierdo <= indiceDerecho) {
            int indiceMedio = (indiceIzquierdo + indiceDerecho) / 2;
            int resultadoComparacion = arreglo[indiceMedio].compareToIgnoreCase(palabraBuscada);

            if (resultadoComparacion == 0) {
                return indiceMedio; // encontrada
            } else if (resultadoComparacion < 0) {
                indiceIzquierdo = indiceMedio + 1; // buscar derecha
            } else {
                indiceDerecho = indiceMedio - 1; // buscar izquierda
            }
        }
        return -1; // no encontrada
    }
}