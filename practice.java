import java.util.Scanner;
public class practice {
    public static void main(String[] args) {
        
        //Create a program that takes two numbers and shows result of all arithmetic operators(+,-,*,/,%)
        /*  Scanner sc = new Scanner(System.in);

        System.out.println("Enter two number: ");
        System.out.print("Num1: ");
        int a = sc.nextInt();
        System.out.print("Num2: ");
        int b = sc.nextInt();


        int add = a + b;
        int subtract = a - b;
        int multiply = a * b;
        int divide = a / b;
        int remainder = a % b;

         System.out.println("Add: "+add);
         System.out.println("Subtract: "+subtract);
         System.out.println("Multiply: "+multiply);
         System.out.println("Divide: "+divide);
         System.out.println("Modulo: "+remainder);

        */
         
        //Create a program to calculate product of two floating points numbers.

       /* 
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter any two number: ");
        System.out.println("Num1: ");
        float a = sc.nextFloat();
        System.out.println("Num2: ");
        float b = sc.nextFloat();

        float c = a * b;
        System.out.println("Answer: "+c);

        */
    
        //Create a program to calculate perimeter of a rectangle.
        /*int result;
        do{
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter four numbers to calculate the perimeter: ");
            System.out.print("Num1: ");
            int a = sc.nextInt();
            System.out.print("Num2: ");
            int b = sc.nextInt();
            System.out.print("Num3: ");
            int c = sc.nextInt();
            System.out.print("Num4: ");
            int d = sc.nextInt();
            result = a + b + c + d;

            System.out.println("Perimeter: "+result+"cm");
        }while(result > 0);

        */

    //Create a program to calculate the Area of a Triangle.
    /* 
    int l,h;
    do{
     Scanner sc = new Scanner(System.in);
     System.out.println("Enter the base and Height of the triangle: ");
     System.out.print("Base: ");
     l = sc.nextInt();
     System.out.print("Height: ");
     h = sc.nextInt();

     double Area= (l * h)/2;

     System.out.println("Area of triangle: "+Area+"cm");

    }while(l > 0 && h > 0);

    */

    //Create a program to calculate simple interest.
   /* 
    Scanner sc = new Scanner(System.in);
    int p ,t;
    float r , result;
     do{
        System.out.println("Enter principle , Time and rate: ");
        System.out.print("Principle: ");
        p = sc.nextInt();
        System.out.print("Time: ");
        t = sc.nextInt();
        System.out.print("Rate: ");
        r = sc.nextFloat();
    
        result = (p * t * (float)r)/100;

        System.out.println("Simple Interest: "+result);    
      
     }while(result > 0);
     */

     //Create a program to calculate Compound interest.
     
     Scanner sc = new Scanner(System.in);
    
     float P,T,R ;
     double result;
     do{
        System.out.println("Enter principle , Time and rate: ");
        System.out.print("Principle: ");
        P = sc.nextFloat();
        System.out.print("Rate: ");
        R = sc.nextFloat();
        System.out.print("Time: ");
        T = sc.nextFloat();
    
        result = P * Math.pow((1 + R/100), T);

        System.out.println("Compound Interest: "+result);    
      
     }while(result > 0);
     

    // Create a program to convert fahrenheit to  Celcius
     /* 
     Float Celsius;
     Scanner sc = new Scanner(System.in);


     do{
     System.out.print("Enter data in Fahrenheit: ");
    
     float f = sc.nextFloat();

     Celsius = (f -32) * 5/9; 
     System.out.println("Celsius: "+ Celsius);

     }while(Celsius > -4 );

    
    */
}
}
