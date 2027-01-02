// Remove duplicate elements from an array.

public class RemoveDuplicates {
    public static void main(String[] args) {
        int[] num = { 10, 20, 30, 40, 50, 90, 5 };
        for(int i = 0; i <num.length; i++){
            for(int j= i+ 1; j<num.length; j++){
                if(num[i] == num[j]){
                    break;
                }
            }
        }
    }
}
