import java.util.Scanner;

public class Nested_Switch_Exm {
    public static void main(String[] args) {
          Scanner sc = new Scanner(System.in);

        int empID = sc.nextInt();
        String department = sc.next();

        switch (empID) {
            case 1:
                
                switch (department) {
                    case "IT":
                        System.out.println("DEPARTMENT OF IT");
                        System.out.println("KUNAL KUSHWAHA");
                        break;
                    case "CS":
                        System.out.println("DEPARTMENT OF CS");
                        System.out.println("ROHAN SHAH");
                        break;
                    case "MANAGEMENT":
                        System.out.println("DEPARTMENT OF MANAGEMENT");
                        System.out.println("RAJ PATIL");
                        break;
                    default:
                        System.out.println("ENTER CORRECT DEPARTMENT");
                        break;
                }
                break;
            case 2:
                
                switch (department) {
                    case "IT":
                        System.out.println("DEPARTMENT OF IT");
                        
                        break;
                    case "CS":
                        System.out.println("DEPARTMENT OF CS");
                        break;
                    case "MANAGEMENT":
                        System.out.println("DEPARTMENT OF MANAGEMENT");
                        break;
                    default:
                        System.out.println("ENTER CORRECT DEPARTMENT");
                        break;
                }
                break;
            case 3:
              
                switch (department) {
                    case "IT":
                        System.out.println("DEPARTMENT OF IT");
                          System.out.println("RAJESH M");
                        break;
                    case "MANAGEMENT":
                        System.out.println("DEPARTMENT OF MANAGEMENT");
                          System.out.println("PARTH N");
                        break;
                    default:
                        System.out.println("ENTER CORRECT DEPARTMENT");
                          System.out.println("VISHAL");
                        break;
                }
                break;

            default:
                System.out.println("ENTER VALID EMP-ID");
                break;
        }

    }
    }
}
