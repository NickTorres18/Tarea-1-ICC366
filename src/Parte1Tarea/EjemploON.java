package Parte1Tarea;

public class EjemploON {
    public static void linearSearch(int[] array, int target) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == target) {
                System.out.println("Elemento " + target + " encontrado en el índice " + i);
                return;
            }
        }
        System.out.println("Elemento " + target + " no encontrado.");
    }

    public static void main(String[] args) {
        int[] numbers = {5, 12, 3, 8, 25};
        linearSearch(numbers, 8);
    }
}
