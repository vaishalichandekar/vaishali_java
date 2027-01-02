// Print the Fibonacci series up to N terms

import java.util.Scanner;

public class Fabonacci {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter The number : - ");
        int n = sc.nextInt();

        int a = 0;
        int b = 1;
        for(int i= 0; i <n; i++){
            System.out.println(a + " ");
            int c = a + b;
            a = b;
            b = c;
        }

        sc.close();

    }
}
