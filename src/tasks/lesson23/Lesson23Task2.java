package tasks.lesson23;

import java.util.Arrays;

/**
 * Написать программу, удаляющую все повторяющиеся целые числа из массива и печатающую результат.
 * Массив должен использоваться тот же самый.
 * На место удаленных элементов ставить цифру 0.
 */

public class Lesson23Task2 {

    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 2, 5, 4, 10, 1};
        System.out.println(Arrays.toString(numbers));

        int[] result = removeDuplicates(numbers);
        System.out.println(Arrays.toString(result));
    }

    public static int[] removeDuplicates(int[] values) {
        for (int i = 0; i < values.length; i++) {
            for (int j = i + 1; j < values.length; j++) {
                if (values[i] == values[j]) {
                    values[j] = 0;
                }
            }
        }
        return values;
    }
}
