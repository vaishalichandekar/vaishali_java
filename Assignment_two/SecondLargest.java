public class SecondLargest {
    public static void main(String[] args) {
        int[] num = { 10, 20, 30, 40, 50, 70 };
        int largest = num[0];
        int secondLarg = num[0];

        for (int i = 0; i < num.length; i++) {
            if (num[i] > largest) {
                secondLarg = largest;
                largest = num[i];
            } else if (num[i] > secondLarg && num[i] != largest) {
                secondLarg = num[i];
            }

        }
        System.out.println("Second Largest number is : " + secondLarg);
    }
}
