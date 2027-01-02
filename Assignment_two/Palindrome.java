// Check whether a number is a palindrome.

public class Palindrome {
    public  static void main(String[] args){
        int num = 123;
        int original = num;
        int reverse = 0;
        while(num>0){
            int digit = num % 10;
            reverse = reverse * 10 + digit;
            num = num/10;
        }
        System.out.println(reverse);

        if(original == reverse){
            System.out.println("The number is plaindrome");
        }
        else{
              System.out.println("The number is not plaindrome");
        }

    }
}
