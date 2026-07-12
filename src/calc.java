import java.util.Scanner;
public class calc {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter int a");
        int a = scanner.nextInt();
        System.out.println("Enter int b");
        int b = scanner.nextInt();
        System.out.println("Enter operator:");
        char operator = scanner.next().charAt(0);

        if (operator == '+'){
            System.out.println("Result: " + (a + b));
        }
        else if (operator == '-'){
            System.out.println("Result: " + (a-b));
        }
        else if (operator == '*'){
            System.out.println("Result: " + (a*b));
        }
        else if (operator == '/') {
            if (b != 0) {
                System.out.println("Result: " + (a / b));
            }
            else {
                System.out.println("Cannot divide by zero");
            }
        }
        else {
            System.out.println("Invalid operator");
        }
        scanner.close();
    }
}
