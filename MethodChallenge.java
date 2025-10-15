import java.util.Scanner;

public class MethodChallenge {

    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Score: ");
        int players_score = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter the players name: ");
        String playersname = sc.nextLine();

        int HighScorePosition = calculateHighScorePosition(players_score);
        displayHighScorePosition(playersname, HighScorePosition);
    
        sc.close();
             
    }

    public static int calculateHighScorePosition(int players_score)
    {
        int position = 4;
        if(players_score >= 1000)
        {
            position = 1;
        }

        else if(players_score >= 500)
        {
            position = 2;
        }

        else if(players_score >= 100)
        {
            position = 3;
        }

         return position;
        

    }
    
    public static void displayHighScorePosition(String playersname, int HighScorePosition)
    {
  
            System.out.println(playersname + " managed to get into position " + HighScorePosition+"  on the high score list.");
        
    }

}
