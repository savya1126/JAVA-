import java.util.Scanner;
class info{
    String name;
    int age ;
    String hobby ;
}

class game{
    String name;
    String Type ;
}

public class Main 
{
    public static void main(String[] args) 
    
{
        Scanner sc = new Scanner(System.in);
        info person = new info();
    
//Name input
                System.out.print("Enter Your Name:");
                person.name = sc.nextLine();
                System.out.print("Enter Your Age: ");
                person.age = sc.nextInt();
                sc.nextLine();       

            while (true) 
            {
                System.out.println("Have any hobby? If yes type 'Y' and If no type 'N'");
                String choice = sc.nextLine();
            
                if(choice.equalsIgnoreCase("Y"))
                {
                  System.out.println("Enter Your Hobby: ");
                  person.hobby = sc.nextLine();
                  break;
                    
                }
                 
                 else if(choice.equalsIgnoreCase("N"))
                 {
                    System.out.println("No hobby entered");
                    break;
                 }
                else
                {
                    System.out.println("Invalid input please type 'Y' or 'N'");
                }
            }
//Game input
                game g = new game();
                while(true)
                {
                    System.out.println("Do you play any games? If yes please enter 'Y and 'N' for no..");
                    String choice = sc.nextLine();
                  if(choice.equalsIgnoreCase("Y"))
                  {
                    System.out.print("Enter Your Favourite Game: ");
                    g.name = sc.nextLine();
                    System.out.print("Where can you play the game? ");
                    g.Type = sc.nextLine();
                    break;

                  }

                  else if(choice.equalsIgnoreCase("N"))
                  {
                    System.out.println("Doesn't play any game. ");
                    break;
                  }

                  else{
                     System.out.print("Please enter either 'Y' or 'N'");
                  }
                }

                System.out.println("Name: "+person.name);
                System.out.println("Age: "+person.age);
                System.out.println("Hobby: "+person.hobby);
 
                System.out.println("Game name: "+g.name);
                System.out.println("Playable in: "+g.Type);

                sc.close();
    }
}