import java.util.Scanner;

public class MinutesToYearsandDaysCalculator {
    public static void main(String[] args) {
        System.out.println("Welcome to Minutes to years and days calculator.");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Minute: ");
        long minutes = sc.nextLong();
        printYearsAndDays(minutes);
        //printYearsAndDays();
        sc.close();

        
    }

    public static void printYearsAndDays(long minutes)
    {
         if(minutes < 0)
        {
            System.out.println("Invalid value");
        }
        long minutesperday = 60 * 24;
        long minutesperyear = minutesperday * 365;
        
        long years = minutes / minutesperyear;
        long days = (minutes / minutesperday) % 365;

        System.out.println(minutes + "min = "+ years +" year and "+days+" days");

        
    }
    
}
