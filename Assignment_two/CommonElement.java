// Find common elements between two arrays.

public class CommonElement {

  public static void main(String[] args) {
    int[] num1 = { 10, 20, 50, 5, 80 };
    int[] num2 = { 5, 80, 10, 40, 70 };

    for (int i = 0; i < num1.length; i++) {
      for (int j = 0; j < num2.length; j++) {
        if (num1[i] == num2[j]) {
          System.out.println(num1[i]);
        }
      }
    }
  }
}
