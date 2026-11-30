public class LargestElement {

    public static int findLargest(int[] arr) {

        int largest = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > largest) {
                largest = arr[i];
            }
        }

        return largest;
    }

    public static void main(String[] args) {

        int[] numbers = {12, 45, 7, 89, 23};

        System.out.println("Largest element: " + findLargest(numbers));
    }
}
