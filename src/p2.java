import java.util.Scanner;
public class p2 {
    void main() {
        Scanner sc = new Scanner(System.in);
        int year = sc.nextInt();
        if (year % 400 == 0 || year % 4 == 0 && (year & 100) != 0) {
            IO.println("Leap Year");
        } else {
            IO.println("Not Leap Year");
        }
    }
}

