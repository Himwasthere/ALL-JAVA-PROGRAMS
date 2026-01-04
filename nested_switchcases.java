import java.util.Scanner;

public class nested_switchcases {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int empID = sc.nextInt();
        String department = sc.next();

        switch (empID) {
            case 1:
                System.out.println("KUNAL KUSHWAHA");
                break;
            case 2:
                System.out.println("ROHAN SHAH");
                break;
            case 3:
                System.out.println("EMP NUMBER 3");
                switch (department) {
                    case "IT":
                        System.out.println("DEPARTMENT OF IT");
                        break;
                    case "MANAGEMENT":
                        System.out.println("DEPARTMENT OF MANAGEMENT");
                        break;
                    default:
                        System.out.println("ENTER CORRECT DEPARTMENT");
                        break;
                }
                break;

            default:
                System.out.println("ENTER VALID EMP-ID");
                break;
        }

    }
}
