// Find missing numbers in an array.

public class MissingNumber {
    public static void main(String[] args) {

        int[] arr = { 1, 2, 4, 5, 7, 8, 10 };

        for (int i = 1; i <= 10; i++) {

            boolean found = false;

            for (int j = 0; j < arr.length; j++) {

                if (arr[j] == i) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.print(i + " ");
            }
        }
    }
}
