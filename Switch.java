import java.util.Scanner;

public class Switch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please Enter the variable from A-E");
        char var = sc.next().charAt(0);

         switch (var) {
            case 'A':
                System.out.println("A is Able");
                break;
             case 'B':
                System.out.println("B is Baker");
                break;
             case 'C':
                System.out.println("C is Charlie");
                break;
             case 'D':
                System.out.println("D is Dog");
                break;
             case 'E':
                System.out.println("E is Easy");
                break;
            
         
            default:
            System.out.println("Letter "+var+" Not found");
                break;
         }


     
        }
    }
    

