package Parte1Tarea;

public class EjemploO1 {
    public static void accessElement(int[] array, int index) {
        if (index >= 0 && index < array.length) {
            System.out.println("El elemento en el índice " + index + " es: " + array[index]);
        } else {
            System.out.println("Índice fuera de rango.");
        }
    }

    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50};
        accessElement(numbers, 2);
    }


}
