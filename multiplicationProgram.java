import java.util.Scanner;

public class multiplicationProgram {

    public static int multiply(int num1, int num2) {
        int product = num1 * num2;
        return product;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Give your num1:");
        int a = sc.nextInt();

        System.out.println("Give your num2:");
        int b = sc.nextInt();

        System.out.println("Multiplication is" + " " + multiply(a, b));
    }
}
