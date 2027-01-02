public class BinarySearch {
    public static void main(String[] args) {

        int[] num = { 10, 20, 30, 40, 50, 90, 5 };

        int target = 60;
        int left = 0;
        int right = num.length - 1;
        int index = -1;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            if (num[mid] == target) {
                index = mid;
                break;
            } else if (num[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        if (index != -1) {
            System.out.println("Element found at index: " + index);
        } else {
            System.out.println("Element not found");
        }
    }
}