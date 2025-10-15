public class Methodoverloading {
    public static void main(String[] args) {

        System.out.println("12inch = " + covertToCentimeters(68)+"cm");
        System.out.println("Height in feet converted to inch is: "+ covertToCentimeters(5,8)+"cm");
        
    }
    public static double covertToCentimeters(int Heightininch)
    {
        return Heightininch * 2.54;
    }

    public static double covertToCentimeters(int HeightinFeet, int Heightininch)
    {
        int converttoinches = (HeightinFeet * 12 + Heightininch)  ;
        double converttocm = covertToCentimeters(converttoinches);
        return converttocm;

    }
}