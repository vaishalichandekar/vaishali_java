public class FloydPattern {

  public static void main(String[] args) {
    int num = 1;
    for (int i = 0; i <= 5; i++) {
      //1
      for (int j = 1; j <= i; j++) {
        //1
        System.out.print(num + " ");
        num++;
      }
      System.out.println(" ");
    }
  }
}
