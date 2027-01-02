// Find the frequency of each element
public class Freq {

  public static void main(String[] args) {
    int[] num = { 1, 2, 2, 3, 1, 2, 4, 3 };

    for (int i = 0; i < num.length; i++) {
      int count = 0;
      for (int j = 0; j < num.length; j++) {
        if (num[i] == num[j]) {
          count++;
        }
      }
      System.out.println(num[i] + " appears " + count + " times");
    }
  }
}
