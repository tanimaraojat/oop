import java.util.Scanner;
public class Main {
    public static void main (String[] args){

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter base: ");
        double base = scanner.nextFloat();

        System.out.println("Enter height: ");
        double height = scanner.nextFloat();
        double areaOfTriangle = 0.5*base*height;
        System.out.println("Area: " + areaOfTriangle + "\n");

        System.out.print("Enter radius: ");
        double radius = scanner.nextDouble();
        double volume = (4.0 / 3.0) * Math.PI * Math.pow(radius, 3);
        System.out.println("Volume: " + volume + "\n");

        System.out.println("Enter Celsius: ");
        double celsius = scanner.nextDouble();
        double fahrenheit = (celsius*9.0/5.0) + 32.0;
        System.out.println ("Fahrenheit temp: " + fahrenheit + "\n");

        System.out.print("Enter arm length: ");
        double arm = scanner.nextDouble();
        double areaEquilateral = (Math.sqrt(3) / 4.0) * Math.pow(arm, 2);
        System.out.println("Area: " + areaEquilateral + "\n");

System.out.println("enter a: ");
double a = scanner.nextDouble();
System.out.println("enter b: ");
double b = scanner.nextDouble();
System.out.println("enter c: ");
double c = scanner.nextDouble();
double s = (a + b + c)/3.0;
double areaTriangle = Math.sqrt(s * (s-a)*(s-b)*(s-c));
System.out.println("area: " + areaTriangle);

System.out.println("Enter int:");
int num = scanner.nextInt();
if(num>0){
            System.out.println("num is positive");
        }
        else if (num<0){
            System.out.println("num is negative");
        }
        else {
            System.out.println("num is zero");
        }

        System.out.println("enter an int: ");
        int num2 = scanner.nextInt();
        if (num2 % 2 == 0) {
            System.out.println("num2 is even");
        }
        else{
            System.out.println("num2 is odd");
        }

scanner.close();

    }
}