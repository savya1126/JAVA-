public class DigitSumChallenge {
    public static void main(String[] args) {
        System.out.println("The sum of the digits in number 1259 is "+sumDigits(1259));
        System.out.println("The sum of the digits in number 1000 is "+sumDigits(1000));
        System.out.println("The sum of the digits in number 9 is "+sumDigits(9));


    }
    public static int sumDigits(int n)
    {
        int a = 0, sum = 0;
        if(n < 0)
        {
            return -1;
        }
        
        while(n > 0){
            a = n % 10;
            sum = sum + a;
            n = n / 10;
        
        }
        return sum;
    }
    
}
