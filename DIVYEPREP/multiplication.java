import java.util.Scanner;
public class multiplication {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number : ");
        int n = sc.nextInt();
        int l = 0;
        for(int i = 1 ; i <= 10 ; i++){
          l =  n * i;
          System.out.println(l);
        }
    }
}
