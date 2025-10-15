public class DayofthehWeek {
  public static void main(String[] args) {
    printDayOfWeek(3);
    printWeekDay(6);
     
  }
  public static void printDayOfWeek(int day)
  {
    String nameofDay = switch (day) {
    
        case 0 ->  "Sunday";
        case 1 ->  "Monday";
        case 2 ->  "Tuesday";
        case 3 ->  "Wednesday";
        case 4 ->  "Thursday";
        case 5 ->  "Friday";
        case 6 ->  "Saturday";
        default -> {
            String response = "Invalid Response";
            yield response;
         }
    
  };
  System.out.println(day+" Stands for "+ nameofDay);
}
 public static void printWeekDay(int day)
 {
    if(day == 0)
    {
        System.out.println("Sunday");
    }
    else if(day == 1)
    {
        System.out.println("Monday");
    }
    else if(day == 2)
    {
        System.out.println("Tuesday");
    }
    else if(day == 3)
    {
        System.out.println("Wednesday");
    }
    else if(day == 4)
    {
        System.out.println("Thursday");
    }
    else if(day == 5)
    {
        System.out.println("Friday");
    }
    else if(day == 6)
    {
        System.out.println("Saturday");
    }
    else{
        System.out.println("Invalid");
    }
 }
}
