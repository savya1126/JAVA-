import java.util.Scanner;
class num{
    int num1;
    int num2;
}

public class add  
{
    public static void main(String[] args)
        {
            Scanner sc = new Scanner(System.in);
            num Add = new num();
                System.out.println("Enter number 1: ");
                Add.num1 = sc.nextInt();
                System.out.println("Enter number 2: ");
                Add.num2 = sc.nextInt();
                System.out.println("Sum: "+(Add.num1 + Add.num2));

            while (true) {

                System.out.println("Do you want to add again? If yes type 'Y' , if no type 'N");
                String choice = sc.next();
                if(choice.equalsIgnoreCase("N"))
                {
                    System.out.println("Thank You.");
                    break;
                   
                }
                
                else if(choice.equalsIgnoreCase("Y"))
                {
                      System.out.println("Enter number 1: ");
                     Add.num1 = sc.nextInt();
                     System.out.println("Enter number 2: ");
                     Add.num2 = sc.nextInt();
                     System.out.println("Sum: "+(Add.num1 + Add.num2));
                }
                else{
                    System.out.println("Please enter Y or N only!.................");
                }
            }
           
              sc.close();
        }
}