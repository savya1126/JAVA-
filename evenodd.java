import java.util.Scanner;

class numbers{
       int num;

}


public class evenodd
{
   public static void main(String args[])
   {
        Scanner sc = new Scanner(System.in);
        numbers n = new numbers();

        System.out.println("Enter the number: ");
        n.num = sc.nextInt();
        
            if(n.num % 2 == 0 && n.num != 0)
            {
                System.out.println(n.num+" is an even number.");

            }

            else if(n.num %2 != 0)
            {
                System.out.println(n.num+" is an odd number.");
            }

            else{
                System.out.println("Zero");
            }
   }
}




//Ask the user for a number.

//Print whether it is even or odd.