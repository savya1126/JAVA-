import java.util.concurrent.locks.ReadWriteLock;

public class ThePrimeNumberChallenge {
    public static void main(String[] args) {
        int count = 0;
        for(int i = 10; i <= 50; i++)
        {
            if(isprime(i))
            {
                System.out.println(i+" is a prime number");
                count++;
            }

        }
        System.out.println("There are "+count+" Prime number");
        
    }
    public static boolean isprime(int n)
    {
        
        if(n <= 2)
            {
                return (n == 2);
            }
        for(int divisor = 2; divisor <= n /2 ; divisor++)
        {
            if(n % divisor == 0)
            {
                return false;
            }
            
            
        }
     
        return true;
    

    }
    
}
