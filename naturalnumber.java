import java.util.Scanner;
public class naturalnumber {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Your number");
        int num = sc.nextInt();
        int Sum = 0;

        for( int i = 1 ; i <= num; i++ )
        {
            Sum = Sum + i;
        }

        System.out.println( Sum);
    }
}
