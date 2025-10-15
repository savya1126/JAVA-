import java.util.Scanner;
public class swapnum
{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int c = 0;

        System.out.println("Enter two Numbers");
        System.out.print("Num1 : ");
        int a = sc.nextInt();
        System.out.print("Num2 : ");
        int b = sc.nextInt();

        System.out.println("Before Swapping: ");
        System.out.println(a + " and " + b);

        c = a;
        a = b;
        b = c;
    

        System.out.println("the value of a and b after swapping is : ");
        System.out.println(a +" and "+ b);

    }
}