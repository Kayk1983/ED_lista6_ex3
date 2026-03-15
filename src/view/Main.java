
package view;

import controller.Ordenar_Quick;

public class Main {

    public static void main(String[] args) {

        int[] vetor = {31,32,33,34,99,98,97,96};

        Ordenar_Quick quick = new Ordenar_Quick();

        vetor = quick.quicksort(vetor, 0, vetor.length - 1);

        for (int i : vetor) {
            System.out.print(i + " ");
        }
    }
}