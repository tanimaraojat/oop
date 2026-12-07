import java.util.Scanner;
public class p3 {
    void main(){
        Scanner sc = new Scanner(System.in);
        int[] nums = new int[10];
        int sum = 0;
        IO.println("Enter 10 numbers:");
        for(int i = 0; i < nums.length; i++){
            nums[i] = sc.nextInt();
            sum += nums[i];
        }
        double avg = sum/nums.length;
        IO.println("The average number is " + avg);
        sc.close();
    }
}
