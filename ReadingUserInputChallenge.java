import java.nio.channels.Pipe.SourceChannel;
import java.util.InputMismatchException;
import java.util.Scanner;

public class ReadingUserInputChallenge {
    public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Welcome to Sum Calculator");
            System.out.println("Enter 5 number:");
            int counter = 1;
            int a;
            int sum = 0;

                while(counter <= 5)
                {
                    System.out.print("Enter number #"+counter+": ");
                    String nextNumber  = sc.nextLine();
                   try{
                    int number = Integer.parseInt(nextNumber);
                    counter++;
                    sum = sum + number;
                    } 
                    catch(NumberFormatException baduserinput)
                    {
                        System.out.println("Invalid Number.");
                    }  
                }
                    System.out.println("The Sum of the 5 numbers equal: " +sum);

            }
    }

