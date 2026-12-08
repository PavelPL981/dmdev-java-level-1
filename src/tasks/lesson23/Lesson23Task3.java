package tasks.lesson23;

/**
 * Заданы 2 массива целых чисел произвольной длины.
 * Написать программу, создающую третий массив, представляющий собой слияние 2-х заданных.
 * Пример:
 * 1-й массив: {1, 2, 3, 4, 5}
 * 2-й массив: {5, 6, 7}
 * Результат: {1, 5, 2, 6, 3, 7, 4, 5}
 */

public class Lesson23Task3 {

    public static void main(String[] args) {
        int[] numbers1 = {1, 2, 3, 4, 5};
        int[] numbers2 = {5, 6, 7};

        for (int index : numbers1) {
            System.out.print(index + ", ");
        }
        System.out.println();

        for (int index : numbers2) {
            System.out.print(index + ", ");
        }
        System.out.println();

        int[] result = arraysIntegration(numbers1, numbers2);

        for (int index : result) {
            System.out.print(index + ", ");
        }
        System.out.println();
    }

    public static int[] arraysIntegration(int[] numbers1, int[] numbers2) {
        int[] result = new int[numbers1.length + numbers2.length];
        int count = 0;

        for (int i = 0; i < result.length; i++) {
            if (i < numbers1.length) {
                result[count++] = numbers1[i];
            }
            if (i < numbers2.length) {
                result[count++] = numbers2[i];
            }
        }

        return result;
    }

    private static int[] mergeArrays(int[] values1, int[] values2) {
        int[] resultArray = new int[values1.length + values2.length];
        for (int i = 0, index1 = 0, index2 = 0; i < resultArray.length; ) {
            if (index1 < values1.length && index2 < values2.length) {
                resultArray[i++] = values1[index1++];
                resultArray[i++] = values2[index2++];
            } else if (index1 < values1.length) {
                resultArray[i++] = values1[index1++];
            } else {
                resultArray[i++] = values2[index2++];
            }
        }
        return resultArray;
    }
}
