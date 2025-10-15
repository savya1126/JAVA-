import java.util.Scanner;

class Numbers{
    int num1;
    int num2;
    int num3;
}

public class Largenum
{
   public static void main(String args[])
   {
        Scanner sc = new Scanner(System.in);
        Numbers n = new Numbers();
       
        System.out.println("Enter First Number: ");
        n.num1 = sc.nextInt();

        System.out.println("Enter Second Number: ");
        n.num2 = sc.nextInt();

        System.out.println("Enter Third Number: ");
        n.num3 = sc.nextInt();

        if(n.num1> n.num2)
        {
            if(n.num1>n.num3)
            {
                System.out.println(n.num1+" is the largest number among 3 of these.");
            }

            else if(n.num1<n.num3)
            {
                System.out.println(n.num3+" is the largest number among 3 of these.");
            }
            else{
                System.out.println("First and Third number are same");
            }
        }

        else if(n.num2>n.num1)
        {
            if(n.num2 > n.num3)
            {
                System.out.println(n.num2+ " is the largest number among 3 of these.");
            }

            else if(n.num2 < n.num3)
            {
                System.out.println(n.num3+ " is the largest number among 3 of these.");
            }

            else
            {
                System.out.println("Second and Third Number are same and largest.");
            }
        }

        else if(n.num3>n.num1)
        {
            if(n.num3>n.num2)
            {
                System.out.println(n.num3+ " is the largest.");
            }

            else if(n.num3<n.num2)
            {
                 System.out.println(n.num2+ "is the largest");
            }

            else{
               System.out.println("Second and third number is same and largest.");
            }
        }

        else if (n.num1 == n.num2 && n.num1<n.num3)
        {

            System.out.println("First and Second number are equal and largest.");
        }

        else{
            System.out.println("The number are same.");
        }

        sc.close();
   }
}

/*  Largest of Three Numbers

Take three numbers as input.

Print which one is the largest.*/