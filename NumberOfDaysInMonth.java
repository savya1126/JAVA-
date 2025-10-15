import java.util.Scanner;

public class NumberOfDaysInMonth {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the year: ");
        int year = sc.nextInt();
        System.out.println(isLeapYear(year));
    }
 public static boolean isLeapYear(int year)
 {
    
       if(year >=1 && year<=9999)
       {
         int con1 = year % 4;
         int con2 = year % 100;
         int con3 = year % 400; 
         if((con1 == 0 && con2 != 0) || con3 == 0)
         {
            return true;
         }
         else{
            return false;
         }
       }
       else{
        return false;
       }
}
}
