// Find duplicate elements in an array
public class FindDuplicate {
    public static void main(String[] args) {
        int[] num = { 10, 20, 30, 40, 50, 30, 5 };

        for (int i = 0; i < num.length; i++) {

            for (int j = i + 1; j < num.length; j++) {
                if (num[i] == num[j]) {
                    System.out.println(num[i]);
                    break;
                }
            }
        }

    }
}
