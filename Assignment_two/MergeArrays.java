// Merge two arrays.

import java.util.Arrays;

public class MergeArrays {
    public static void main(String[] args) {
        int[] arr1 = { 10, 20, 30, 40, 50, 90, 5 };
        int[] arr2 = { 8, 5, 6, 9, 10 };

        int[] res = new int[arr1.length + arr2.length];
        int index = 0;

        for (int i = 0; i < arr1.length; i++) {
            res[index] = arr1[i];
            index++;
        }

        for (int i = 0; i < arr2.length; i++) {
            res[index] = arr2[i];
            index++;
        }

        System.out.println(Arrays.toString((res)));
    }
}
