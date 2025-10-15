package Constructorchallenge;

public class Main {
    public static void main(String[] args) {
    Customer customer = new Customer("Ram",90000,"ram@gmail.com");
 
    System.out.println(customer.getName()+" "+customer.getCreditLimit()+" "+customer.getEmailAddress());
    
    
    Customer customer2 = new Customer();
    System.out.println(customer2.getName()+" "+ customer2.getCreditLimit()+" "+customer.getEmailAddress());

    Customer customer3 = new Customer();
    System.out.println(customer3.getName()+" "+customer3.getCreditLimit()+" "+customer3.getEmailAddress());
     
    }

}
