// Find the largest of three numbers.

public class LargestNumber {

  public static void main(String[] args) {
    int num1 = 10;
    int num2 = 50;
    int num3 = 400;
    if (num1 < num2 && num2 > num3) {
      System.out.println("Largest number is :" + num2);
    } else if (num1 > num2 && num1 > num3) {
      System.out.println("Largest number is :" + num1);
    } else {
      System.out.println("Largest number is :" + num3);
    }
  }
}
