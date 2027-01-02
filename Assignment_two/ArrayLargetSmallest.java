public class ArrayLargetSmallest {
    public static void main(String[] args) {
        int[] num = {10,20,30,40,50,90,5};

        int max = num[0];
        int min = num[0];

        for(int i= 0 ; i<num.length;i++){
            if(num[i] > max){
                max = num[i];
            }
            if(num[i] < min){
                min = num[i];
            }   
        }

        System.out.println("largest NNumber is : "+ max);
        System.out.println("Smallest Numeber is : "+ min);


    }
}
