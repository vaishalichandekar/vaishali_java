// Count even and odd numbers in an array.
public class CountEvenOdd {

  public static void main(String[] args) {
    int[] num = { 2, 3, 4, 5, 6, 7, 8, 9, 10 };
    int countEven = 0;
    int countOdd = 0;

    for (int i = 0; i < num.length; i++) {
      if (num[i] % 2 == 0) {
        countEven++;
      } else {
        countOdd++;
      }
    }

    System.out.println("Total Even Numbers: " + countEven);
    System.out.println("Total Odd Numbers: " + countOdd);
  }
}
