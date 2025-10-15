package Constructorchallenge;
public class Customer{
    private String name;
    private double creditLimit;
    private String emailAddress;

    public Customer()
    {
        this("Dan",80000,"Dan@gmail.com");
    }

    public Customer(String name, String emailAddress)
    {
        this(name, 1000, emailAddress);
    }

    public Customer(String name, double creditLimit, String emailAddress)
    {
        this.name = name;
        this.creditLimit = creditLimit;
        this.emailAddress = emailAddress;


    }


    public String getName() {
        return this.name;
    }

    public double getCreditLimit() {
        return this.creditLimit;
    }

    public String getEmailAddress() {
        return this.emailAddress;
    }
    

    

   


  
    

}