import java.util.Scanner;

public class forloops {
    public static void main(String[] args) {
        // print revrse of a number

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for (int i = n; i > 0; i = i / 10) {
            int lastDigit = i % 10;
            System.out.print(lastDigit);

        }

    }
}
