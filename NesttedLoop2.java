import java.util.Scanner;

public class NesttedLoop2 {
    // inverted star pattern
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("How many lines you wanted to Print???");
        int n = sc.nextInt();
        for (int line = 1; line <= n; line++) {
            for (int star = 1; star <= n - line + 1; star++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}