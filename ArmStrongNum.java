import java.util.Scanner;


public class ArmStrongNum {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to armstong calculator. ");
        System.out.println("Enter the number: ");
        int num = sc.nextInt();
        
        boolean result = armstrongnum(num);
            
        if(result)
        {
            System.out.println("true");
        }

        else{
            System.out.println("False");
        }
    }

    public static boolean armstrongnum(int n)
    {
        int digits = noOfdigits(n);
        int temp = n;
        int sum = 0;

        while(temp != 0)
        {
            int digit = temp % 10;
            sum += pow(digit,digits);
            temp /= 10;
        }
    
        return sum == n;
    }

    public static int pow(int num1 , int num2)
    {
        int result = num1;
        int i = 0;
        while(i < num2)
        {
            result *= num1;
            i++;
        }
            return result;
    }

    public static int noOfdigits(int num)
    {
        int digits = 0;
        while( num != 0)
        {
            digits++;
            num  =num / 10;
        }

        return digits;

    }


}

 