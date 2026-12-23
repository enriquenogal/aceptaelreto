//mle
package unresolved;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Scanner;

public class Ejercicio848b {

    static class Nodo {

        int idNodo;
        int caminos;
        int[] enlaces;
        char tipo;

        public Nodo(int idNodo, int caminos, int[] enlaces, char tipo) {
            this.idNodo = idNodo;
            this.caminos = caminos;
            this.enlaces = enlaces;
            this.tipo = tipo;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numNodos;
        while (sc.hasNextLine()) {
            numNodos = Integer.parseInt(sc.nextLine());
            leerDatos(sc, numNodos);
        }
    }

    private static void leerDatos(Scanner sc, int numNodos) {
        Nodo[] nodos = new Nodo[numNodos + 1];
        int numEnlaces, caminos = 1;
        String tipo;
        int[] enlaces;

        for (int idNodo = 1; idNodo < numNodos + 1; idNodo++) {
            numEnlaces = sc.nextInt();

            if (numEnlaces == 0) {
                tipo = sc.next();
                nodos[idNodo] = new Nodo(idNodo, caminos, null, tipo.charAt(0));
            } else {
                enlaces = new int[numEnlaces];

                for (int i = 0; i < numEnlaces; i++) {
                    enlaces[i] = sc.nextInt();
                }

                nodos[idNodo] = new Nodo(idNodo, caminos, enlaces, '0');
            }

            caminos = 0;
            sc.nextLine();
        }

        tratarCaso(nodos);
    }

    private static void tratarCaso(Nodo[] nodos) {
        ArrayDeque<Integer> pdtesProcesar = new ArrayDeque<Integer>();
        HashSet<Integer> sNodosF = new HashSet<Integer>();
        HashSet<Integer> sNodosA = new HashSet<Integer>();

        pdtesProcesar.addLast(1);

        Nodo procesando;
        int nodosF = 0, nodosA = 0, tmp, idProcesando;

        while (!pdtesProcesar.isEmpty()) {
            idProcesando = pdtesProcesar.pollFirst();
            procesando = nodos[idProcesando];

            if (procesando.enlaces != null) {
                for (int i = 0; i < procesando.enlaces.length; i++) {
                    tmp = procesando.enlaces[i];
                    nodos[tmp].caminos = (nodos[tmp].caminos + procesando.caminos) % 1000000007;
                    pdtesProcesar.addLast(tmp);
                }
            } else {
                if (procesando.tipo == 'F') {
                    sNodosF.add(idProcesando);
                } else {
                    sNodosA.add(idProcesando);
                }
            }
        }

        for (Integer indice : sNodosF) {
            nodosF = (nodosF + nodos[indice].caminos) % 1000000007;
        }

        for (Integer indice : sNodosA) {
            nodosA = (nodosA + nodos[indice].caminos) % 1000000007;
        }

        System.out.println(nodosF + " " + nodosA);
    }
}