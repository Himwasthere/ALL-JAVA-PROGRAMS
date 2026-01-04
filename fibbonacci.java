import java.util.Scanner;

//i th fibonacci number
public class fibbonacci {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your Number :");
        int n = sc.nextInt();

        int a = 0;// initial value
        int b = 1; // current value

        int count = 2;

        while (count <= n) {

            int temp = b;
            b = b + a;
            a = temp;
            count++;

        }
        System.out.println(b);

    }

}
