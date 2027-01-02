// Reverse an array without using another array.

import java.util.Arrays;

public class ReverseArray {
    public static void main(String[] args) {
        int[] num = { 10, 20, 30, 40, 50, 90, 5 };

        int swap = num.length - 1;

        for (int i = 0; i < swap; i++) {
            int temp = num[i];
            num[i] = num[swap];
            num[swap] = temp;
            swap--;
        }
        System.out.println(Arrays.toString(num));
    }
}
