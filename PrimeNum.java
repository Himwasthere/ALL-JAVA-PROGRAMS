import java.util.Scanner;

public class PrimeNum {

    public static boolean isPrime(int n) {
        // if n = 2
        if (n == 2) {
            return true;
        }

        // check for any number
        for (int i = 2; i <= n - 1; i++) {
            if (n % i == 0) {
                return false;
            }
        }

        return true;

    }

    public static void main(String[] args) {
        System.out.println(isPrime(7));
    }

}
