

public class loop {
    void main() {

        System.out.println("\nEven Series for loop:");
        for (int i = 2; i <= 20; i += 2) {
            System.out.print(i + " ");
        }

        System.out.println("\n\nEven Series while:");

        int i = 2;
        while (i <= 20) {
            System.out.print(i + " ");
            i += 2;
        }
        System.out.println("\n\nEven Series do while:");

        i = 2;
        do {
            System.out.print(i + " ");
            i += 2;
        } while (i <= 20);
        System.out.println("\n\nOdd Series for loop:");

        for (i = 1; i <= 19; i += 2) {
            System.out.print(i + " ");
        }

        System.out.println("\n\nOdd Series while:");

        i = 1;

        while (i <= 19) {
            System.out.print(i + " ");
            i += 2;
        }
        System.out.println("\n\nOdd Series do while");

        i = 1;

        do {
            System.out.print(i + " ");
            i += 2;
        } while (i <= 19);
        int sum = 0;

        for (i = 2; i <= 20; i += 2) {
            sum += i;
        }

        System.out.println("\n\nSum of Even Series for loop: " + sum);
        sum = 0;
        i = 2;

        while (i <= 20) {
            sum += i;
            i += 2;
        }

        System.out.println("Sum of Even Series while: " + sum);
        sum = 0;
        i = 2;

        do {
            sum += i;
            i += 2;
        } while (i <= 20);

        System.out.println("Sum of Even Series do while " + sum);
        sum = 0;

        for (i = 1; i <= 19; i += 2) {
            sum += i;
        }

        System.out.println("\nSum of Odd Series for lop: " + sum);
        sum = 0;
        i = 1;

        while (i <= 19) {
            sum += i;
            i += 2;
        }

        System.out.println("Sum of Odd Series while: " + sum);
        sum = 0;
        i = 1;

        do {
            sum += i;
            i += 2;
        } while (i <= 19);

        System.out.println("Sum of Odd Series do while: " + sum);


    }
}
