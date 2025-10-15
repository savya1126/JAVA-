public class AreaCalculator {
    public static void main(String[] args) {
        

        System.out.println("Area of Circle : "+area(5));
        System.out.println("Area of Rectangle : "+area(5,10));

        
    }
    public static double area(int radius)
    {
        double areaofcircle;
        if(radius < 0)
        {
            return -1.0;
        }
        else{
             areaofcircle = Math.PI * radius * radius;
        }
        return areaofcircle; 
    }

    public static double area(double x , double y)
    {
        if(x < 1 || y <1)
        {
            return -1;
        }        
        return x * y;
    }
    
}
