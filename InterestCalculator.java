public class InterestCalculator {
    public static void main(String[] args) {
        for(double i = 7.5; i <= 10; i += 0.25 )
        {
            System.out.println("The interest amount of 100 dollar for "+i+"% is "+calculateInterest(100, i)+"$ .");
        }
        
    }
    public static double calculateInterest(double amount, double interestRate)
    {
        return (amount * (interestRate / 100));
    }
    
}
