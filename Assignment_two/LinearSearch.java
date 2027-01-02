// Search an element using linear search.
public class LinearSearch {
    public static void main(String[] args) {
        int[] num = { 10, 20, 30, 40, 50, 90, 5 };

        int findNum = 5;
        int index = -1;

        for (int i = 0; i < num.length; i++) {
            if (num[i] == findNum) {
                index = i;
                break;
            }
        }

        if (index != -1) {
            System.out.println("Elements are found at index : " + index);

        } else {
            System.out.println("Elements Not found");
        }

    }
}
