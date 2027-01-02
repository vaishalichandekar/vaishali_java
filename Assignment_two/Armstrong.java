// Check whether a number is an Armstrong number.
public class Armstrong {
    public  static void main(String[] args){
        int num = 153;
        int original = num;
        int sum =0;

        while (num>0) {
            int digit = num % 10;
            sum  = sum  +(digit *digit *digit);
            num = num/10;
        }
        System.out.println(sum);
        if(original == sum){
            System.out.println("The number is Armstrong");
        }
        else{
            System.out.println("The number is not Armstrong");
        }
    }
}
