import java.util.Arrays;

public class reverse_array {
    // reversing the array with general swap method
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8 };
        System.out.println("THE ARRAY BEFORE REVERSING " + Arrays.toString(arr));
        reverse(arr);
        System.out.println("THE ARRAY AFTER REVERSING" + Arrays.toString(arr));
    }

    static void reverse(int[] arr) {
        int start = 0;
        int end = arr.length - 1;

        while (start < end) {
            swap(arr, start, end);
            start++;// shifting start towards right
            end--;// shifting end towards left
        }
    }

    static void swap(int[] arr, int start, int end) {
        int temp = arr[start];
        arr[start] = arr[end];
        arr[end] = temp;

    }
}
