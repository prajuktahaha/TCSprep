import java.util.Scanner;
public class palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of n : ");
        int n = sc.nextInt();
        int temo = n;
        int rev = 0;
        while(n > 0){
            int digit = n % 10;
            n /= 10;
            rev = rev * 10 + digit;
        }
        if(temo == rev){
            System.out.println("Its palindrome");
        }
        else{
            System.out.println("its not palindrome");
        }
    }
}
