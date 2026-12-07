import java.util.Scanner;
public class p32 {
    void main(){
        Scanner sc = new Scanner(System.in);
        IO.println("Enter grade");
        double grade = sc.nextDouble();
        IO.println("complete?");
        boolean completed = sc.nextBoolean();
        if(completed){
            if(grade >=3.5){
                IO.println("You got a medal");
            }
            else{
                IO.println("You got no medal");
            }
        }
        else{
            IO.println("complete semester first");
        }
        sc.close();
    }
}
