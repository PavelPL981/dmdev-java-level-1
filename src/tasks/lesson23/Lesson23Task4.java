package tasks.lesson23;

import java.util.Arrays;

/**
 * Написать функцию linearize, которая принимает в качестве параметра двумерный массив
 * и возвращает одномерный массив со всеми элементами двумерного.
 */

public class Lesson23Task4 {

    public static void main(String[] args) {
        int[][] array = {
                {0, 1, 2},
                {3, 4},
                {5, 6, 7, 8}};

        int[] result = linearize(array);
        System.out.println(Arrays.toString(result));
    }

    public static int[] linearize(int[][] array) {
        int size = 0;
        for (int i = 0; i < array.length; i++) {
            size += array[i].length;
        }

        int[] result = new int[size];
        int index = 0;
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                result[index] = array[i][j];
                index++;
            }
        }
        return result;
    }
}
