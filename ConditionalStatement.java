import java.util.Scanner;
public class ConditionalStatement {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

       /*  System.out.print("Enter a number: ");
        int n = sc.nextInt();

         System.out.print("Enter a number: ");
        int i = sc.nextInt();

        System.out.print("Enter a number: ");
        int j = sc.nextInt();
        */

       /*  if(n >= 1)
        {
            System.out.println("Positive");
        }

        else if(n < 0)
        {
            System.out.println("Negative");

        }

        else
        {
            System.out.println("Zero.");
        }
            */

            /* 
        if(n % 2 == 0 && n >=0)
        {
            System.out.println("Even");
        }
        
        else if(n % 2 != 0)
        {
            System.out.println("Odd");
        }

        else
        {
            System.out.println("Negative number");
        } */

        /* 
        if(n > i && n >j)
        {
            System.out.println(n + " is the greatest among 3 numbers.");
        }

        else if(i > n && i > j)
        {
            System.out.println(i + " is the greatest amonge 3 numbers.");
        }

        else if(j > n && j > i)
        {
            System.out.println(j + " is the greatest among 3 numbers.");
        }
        
        */
        
        
          /*  System.out.print("Enter a year: ");
            int n = sc.nextInt();
            if(n % 4 == 0 &&  n % 100 != 0 || n % 400 == 0 )
               {
                System.out.println("Leap Year");
                }

            else{
                System.out.println("Not leap year.");
                }
    */

         int n;
        
        do
        {
            System.out.println(" Enter the score: ");
            n = sc.nextInt();

        if (n >= 90)
        {
            System.out.println("A");
        }

        else if(n >=75)
        {
            System.out.println("B");
        }
        else if(n>=60)
        {
            System.out.println("C");
        }
        else if(n>=30)
        {
            System.out.println("D");
        }
        else if(n > 0)
        {
            System.out.println("F");
        }
          
        }while(n>0);


         
    }
}
