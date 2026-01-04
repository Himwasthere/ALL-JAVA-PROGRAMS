import java.util.Scanner;

public class number_reverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER YOUR NUMBER YOU WANTS TO REVERSE :");
        int num = sc.nextInt();
        int ans = 0;
        while (num > 0) {
            int rem = num % 10;// taking number 1234567 % 10 = 7
            num = num / 10;// removing from main number 1234567/10 = 123456
            ans = (ans * 10) + rem;// answer changes (0 * 10) + rem(7) = 7
        }
        System.out.println("REQUIRED OUTPUT");// output
        System.out.println(ans);// output

    }
}
