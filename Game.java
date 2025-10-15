
import java.util.Scanner;
public class Game{
        public static void main(String args[])
    {
            Scanner sc = new Scanner(System.in);
            int myNumber = (int)((Math.random()) *100);
            int userNum = 0;
      
                do{
                    System.out.println("Guess my number: ");
                    userNum = sc.nextInt();

                    if(myNumber == userNum)
                    {
                        System.out.println("Wohooo you got it.");
                        break;
                    }

                    else if(myNumber > userNum)
                    {
                        System.out.println("Your number is lesser.");
                    }

                    else{
                        System.out.println("Your number is greater.");
                    }
                }while(userNum >= 0);

            System.out.print("My number was: ");
            System.out.println( myNumber );
            sc.close();
    }
}