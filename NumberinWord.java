import java.util.Scanner;

public class NumberinWord {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number: ");
        int num = sc.nextInt();;

        System.out.println(num +" in word is "+printNumberInWord(num)+".");
        
    } 
    public static String printNumberInWord(int number)
    {
        switch(number){
            case 0: return "ZERO";
            case 1: return "ONE";
            case 2: return "Two";
            case 3: return "Three";
            case 4: return "Four";
            case 5: return "Five";
            case 6: return "Six";
            case 7:return "Seven";
            case 8: return "Nine";
            case 9: return "Nine";  
            default: return "Other";

                

        }
    }
}
