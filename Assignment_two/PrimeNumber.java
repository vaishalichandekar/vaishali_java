// Check whether a number is prime.

public class PrimeNumber {

  public static void main(String[] args) {
    int num = 4;

    if (num <= 1) {
      System.out.println("The number is not prime");
    } else {
      int i;

      for (i = 2; i < num; i++) {
        if (num % i == 0) {
          break;
        }
      }

      if (i == num) {
        System.out.println("The number is prime");
      } else {
        System.out.println("The number is not prime");
      }
    }
  }
}
