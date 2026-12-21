import java.util.Scanner;
import java.util.Scanner;
public class numberofdigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number : ");
        int n = sc.nextInt();
        int digit = 0;
        while(n > 0){
            n = n/10;
            digit++;
        }
        System.out.println("Totals digits are : " + digit);
    }
}
