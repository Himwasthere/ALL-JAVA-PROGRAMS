import java.util.Scanner;

public class SwapValues {

    public void Swap(int a, int b) {
        // Swap
        int temp = a;
        a = b;
        b = temp;

        System.out.println("Value of a:" + a);
        System.out.println("Value of a:" + b);

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Give your first value :");
        int a = sc.nextInt();
        System.out.println("Give your Second value :");
        int b = sc.nextInt();

        System.out.println("Here a is:" + a);
        System.out.println("Here b is:" + b);

        System.out.println("After Swap values become ");
        SwapValues values = new SwapValues();

        values.Swap(a, b);
    }
}
