
import java.util.Scanner;

public class p34 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter how many numbers: ");
        int n = sc.nextInt();

        int[] numbers = new int[n];

        System.out.println("Enter the numbers:");

        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }

        int max = numbers[0];

        for (int i = 1; i < n; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }

        System.out.println("Greatest number = " + max);

        System.out.print("Enter a number to check prime: ");
        int nn = sc.nextInt();

        boolean isPrime = true;

        if (nn <= 1) {
            isPrime = false;
        }
        else {
            for (int i = 2; i < nn; i++) {
                if (nn % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }

        if (isPrime) {
            System.out.println(nn + " is a prime number.");
        }
        else {
            System.out.println(nn + " is not a prime number.");
        }

        System.out.println("Reversed series:");

        for (int i = n - 1; i >= 0; i--) {
            System.out.print(numbers[i] + " ");
        }

        sc.close();
    }
}
