
import java.util.Arrays;

public class swap_array {

    static void swap(int[] arr, int num1, int num2) {

        int temp = arr[num1];
        arr[num1] = arr[num2];
        arr[num2] = temp;

    }

    public static void main(String[] args) {

        int[] arr = { 2, 3, 5, 6, 7, 13, 12, 45, 67 };
        System.out.println("THE ARRAY BEFORE SWAPPING  " + Arrays.toString(arr));
        // creating swap method
        swap(arr, 2, 7);
        System.out.println("THE ARRAY AFTER SWAPPING ELEMENT AT INDEX 2 & 7 " + Arrays.toString(arr));
    }

}
