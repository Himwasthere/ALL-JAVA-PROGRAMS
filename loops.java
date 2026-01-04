import java.util.Scanner;

public class loops {
    public static void main(String[] args) {
        // int i = 1;
        // while (i <= 10) {
        // System.out.print(i+" ");
        // i++;
        // }

        // int i = 1;
        // Scanner sc = new Scanner(System.in);

        // System.out.println("ENTER YOUR NUMBER :");
        // int n = sc.nextInt();

        // while (i <= n) {
        // System.out.println(i);
        // i++;
        // }

        // sum on n natural numbers
        int i = 1;
        Scanner sc = new Scanner(System.in);

        System.out.println("ENTER YOUR NUMBER :");
        int n = sc.nextInt();

        int sum = 0;

        while (i <= n) {
            sum = sum + i;
            i++;
            System.out.println(sum);
        }

    }
}
