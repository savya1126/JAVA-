public class PlayingCat {
    public static void main(String[] args) {
        Boolean answer = isCatPlaying(false, 35);
        System.out.println(answer);
        
    }
    public static Boolean isCatPlaying(Boolean summer, int temperature)
    {
      if (temperature >= 25 && temperature <=35)
      {
        return true;
      }

      else if(summer && temperature >= 25 && temperature <= 45)
      {
        return true;
      }

      else{
        return false;
      }
    }
}
