import java.util.Scanner;
public class Reverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Number Reverser.");
        System.out.print("Enter the number- ");
        int n = sc.nextInt();
        int original = n;
        int reversed = reverse(n);
        
        System.out.println("Actual Number: "+original);
        System.out.println("Reversed Number: "+reversed);
    }

    public static int reverse(int n)
    {
        int num = String.valueOf(n).length();
        int reversed = 0;


        for(int i = 1; i <= num; i++ )
        {
            int a = n % 10;
            reversed = reversed * 10 + a;
            n = n/10;
            
        }

        return reversed;

    }
}

