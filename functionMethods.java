import java.util.Scanner;

public class functionMethods {
    public void printHelloWorld() {
        System.out.println("Hello World");
        System.out.println("Hello World");
        System.out.println("Hello World");
    }

    public static void CalculateSum(int a, int b) {

        int sum = a + b;
        System.out.println("SUM IS:" + sum);

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Input a:");
        int a = sc.nextInt();
        System.out.println("Input b:");
        int b = sc.nextInt();

        CalculateSum(a, b);

    }

}
