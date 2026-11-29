package tasks.lesson23;

/**
 * Напишите программу, которая циклически сдвигает элементы массива вправо на одну позицию, и печатает результат.
 * Цикличность означает, что последний элемент массива становится самым первым его элементом.
 */

public class Lesson23Task1 {

    public static void main(String[] args) {
        int[] values = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        for (int value : values) {
            System.out.print(value);
        }
        System.out.println();

        int[] reverse = reverse(values);

        for (int number : reverse) {
            System.out.print(number);
        }
    }

    public static int[] reverse(int[] values) {
        int[] result = new int[values.length];

        for (int i = 0; i < values.length; i++) {
            result[i] = values[values.length - i - 1];
        }

        return result;
    }
}
