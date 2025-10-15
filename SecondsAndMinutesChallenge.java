public class SecondsAndMinutesChallenge {
    public static void main(String[] args) {
        System.out.println(getDurationString(3945));
        System.out.println(getDurationString(60, 3945));
    }

    public static String getDurationString(int seconds)
    {
        if(seconds >= 0 )
        {
           int minutes = seconds / 60;
           return getDurationString(minutes,seconds % 60);
        }
        else{
            System.out.println("Invalid Time");
        }

        return "";
       
    }

    public static String getDurationString(int minutes, int seconds)
    {
         if(seconds >= 0 || seconds > 59 && minutes >= 0)
        {
           int hours = minutes / 60;
           int remainingMinutes = minutes % 60;
           int remainingSeconds = seconds % 60;
           return hours +"h " +remainingMinutes + "m " +remainingSeconds + "s ";
        }
        else{
            System.out.println("Invalid Time");
        }

        return "";
    }
    

    
}
