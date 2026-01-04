public class PrintChar {
    public static void main(String[] args) {
        int n = 5;
        for (int line = 1; line <= n; line++) {
            for (int number = 1; number <= line;) {
                System.out.print(number);
                number++;
            }
            System.out.println();
        }
    }
}
