import java.util.Scanner;

public class Sumof3and5 {
    public static void main(String[] args) {

        int sum = 0;
        int count = 0;

        for(int i = 1; i <= 1000 ; i++)
        {
            if((i % 3 == 0) && (i % 5 == 0))
            {
                System.out.println(i);
                sum = sum + i;
                count++;
                if(count == 5)
                {
                    System.out.println("Five numbers found - Exiting the Loop");
                    break;
                }
            
                //System.out.println(add);
            }
        
        }
        System.out.println("Sum of numbers: "+sum);

    }
}
