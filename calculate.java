import java.util.Scanner;

class number
{
    int num1;
    int num2;
}

public class calculate
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        number n = new number();
        
        System.out.println("Enter number 1: ");
        n.num1 = sc.nextInt();

        System.out.println("Enter number 2: ");
        n.num2 = sc.nextInt();

        int add = n.num1 + n.num2;
        int sub = n.num1 - n.num2;
        int mul = n.num1 * n.num2; 

        System.out.println("Sum: "+add);
        System.out.println("Difference: "+sub);
        System.out.println("Product: "+mul);

        if(n.num2 != 0)
        {
            int div = n.num1 / n.num2;
            System.out.println("Quotient: "+div);
        }

        else{
            System.out.println("Quotient: Cannot divide by zero.");
        }

        sc.close();

    }
}





/*Take two numbers as input and print their:
Sum
Difference
Product
Quotient*/