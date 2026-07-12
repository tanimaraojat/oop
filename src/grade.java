import java.util.Scanner;

public class grade {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter score:");
        double score = scanner.nextDouble();

        if(score>=99){
            System.out.println("Grade: A+");
        }
        else if (score>= 80){
            System.out.println("Grade: A");
        }
        else if (score>=70){
            System.out.println("Grade: A-");
        }
        else if (score>=60){
            System.out.println("Grade: B");
        }
         else if (score>=40){
            System.out.println("Grade: C+");
        } else if (score >= 0) {
            System.out.println("Grade: F");
        } else {
            System.out.println("Invalid score");
        }
scanner.close();
}
}