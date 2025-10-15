import java.util.Scanner;

import javax.print.DocFlavor.STRING;

public class PaintJob {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Do you know width, height, areaPerBucket and ExtraBuckets details?");
        System.out.println("If yes, please enter 'Y' and if no enter 'N'");
        String answer = sc.nextLine();

    

            if(answer.equalsIgnoreCase("Y"))
            {
                System.out.print("Enter the Width: ");
                double width = sc.nextDouble();

                System.out.print("Enter the Height: ");
                double height = sc.nextDouble();

                System.out.print("What is the areaPerBucket?: ");
                double areaPerBucket = sc.nextDouble();

                System.out.print("Number of the extra Buckets ?: ");
                double extraBuckets = sc.nextDouble();

                System.out.println("Well! You need to buy "+getBucketCount(width, height, areaPerBucket, extraBuckets)+" Buckets now.");      
            }

            else if(answer.equalsIgnoreCase("N"))
            {
                System.out.println("Do you Know width, height, Area Per Bucket? ");
                System.out.println("If yes, please enter 'yes' and if no enter 'no'");
                String result = sc.nextLine();

                if(result.equalsIgnoreCase("yes"))
                {
                    System.out.print("Enter the Width: ");
                    double width = sc.nextDouble();

                    System.out.print("Enter the Height: ");
                    double height = sc.nextDouble();

                    System.out.print("What is the areaPerBucket?: ");
                    double areaPerBucket = sc.nextDouble();

                    System.out.println("Well! You need to buy "+getBucketCount(width, height, areaPerBucket)+" Buckets now.");      

                }
                
                else if(result.equalsIgnoreCase("no")){

                    System.out.println("Do you Know Area and Area Per Bucket? ");
                    System.out.println("If yes, please enter 'y' and if no enter 'n'");
                    String input = sc.nextLine();

                    if(input.equalsIgnoreCase("y"))
                    {
                        System.out.print("Enter the Area: ");
                        double area = sc.nextDouble();

                        System.out.print("What is the areaPerBucket?: ");
                        double areaPerBucket = sc.nextDouble();

                        System.out.println("Well! You need "+getBucketCount(area, areaPerBucket)+" Bucket of Paints");

                    }
                    else if(input.equalsIgnoreCase("n")){
                        System.out.println("Thank You");
                    }

                }


            
    }
        
        
    }
    public static int getBucketCount(double width,double height,double areaPerBucket, double extraBuckets)
    {
         if(width <= 0 || height <= 0 || areaPerBucket <= 0 || extraBuckets <= 0)
        {
            return -1;
        }
        else{
            double area = width * height;
            int numberofBuckets = (int)Math.ceil((area / areaPerBucket) - extraBuckets);
            return numberofBuckets;


        }   
      
    }

    public static int getBucketCount(double width, double height, double areaPerBucket)
    {
        if(width <= 0 || height <= 0 || areaPerBucket <= 0 )
        {
            return -1;
        }
        else{
            double area = width * height;
            int numberofBuckets = (int)Math.ceil(area/areaPerBucket);
            return numberofBuckets;
        }
    }

    public static int getBucketCount(double area, double areaPerBucket)
    {
        if (area <= 0 || areaPerBucket <= 0) {
            return -1;     
        }
        else{
            int numberofBuckets = (int)Math.ceil(area/areaPerBucket);
            return numberofBuckets;
        }

    }
}
