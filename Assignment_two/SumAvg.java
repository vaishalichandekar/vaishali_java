// Find the sum and average of array elements.

public class SumAvg {
    public static void main(String[] args) {
        int[] num = { 10, 20, 30, 40, 50, 90, 5 };
        double sum = 0;

        for (int i = 0; i < num.length; i++) {
            sum = sum + num[i];

        }
        double avg = sum / num.length;
        System.out.println("Sum is : " + sum);
        System.out.println("Avg is : " + avg);
    }

}
