import java.util.Arrays;
import java.util.Scanner;

public class multidimensional_array {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int[][] arr = new int[3][3];
        System.out.println(arr.length);// no of rows

        System.out.println("ENTER THE INPUT :");

        // code for taking input for 2D Array!!
        for (int row = 0; row < arr.length; row++) {
            for (int col = 0; col < arr[row].length; col++) {
                arr[row][col] = sc.nextInt();
            }
        }

        // just give the input 1 2 3 4 5 6 7 8 9

        // Output code 2D
        // for (int row = 0; row < arr.length; row++) {
        // for (int col = 0; col < arr[row].length; col++) {
        // System.out.print(arr[row][col] + " ");
        // }
        // System.out.println();
        // }

        // FROM ABOVE CODE O/P WILL BE
        // 1 2 3
        // 4 5 6
        // 7 8 9

        for (int row = 0; row < arr.length; row++) {
            System.out.println(Arrays.toString(arr[row]));
        }

        // From above code the ouput will be
        // [1, 2, 3]
        // [4, 5, 6]
        // [7, 8, 9]

        // ENHANCED FOR LOOP FOR OUTPUT
        // for(int[] a : arr) {
        // System.out.println(Arrays.toString(a));
        // }

    }

}
