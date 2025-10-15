package ClassesChallenge;

public class Account {

    
    private String account_number;
    private double account_balance;
    private String customer_name;
    private String email;
    private String phone_number;

    public void depositFunds(double depositAmount){
        account_balance += depositAmount;
        System.out.println("Deposit of $"+depositAmount + " made. New balance is $"+account_balance);
    }

     public void withdrawalFunds(double withdrawalAmount){
        if(account_balance - withdrawalAmount < 0)
        {
            System.out.println("Insufficient Funds! You only have $" + account_balance + " in your account" );
        }
        else{
        account_balance -= withdrawalAmount;
        System.out.println("Withdrawal of $"+ withdrawalAmount + " made. Remaining balance is $"+account_balance);
        }
    }

    public String getAccount_number() {
        return this.account_number;
    }

    public void setAccount_number(String account_number) {
        this.account_number = account_number;
    }

    public double getAccount_balance() {
        return this.account_balance;
    }

    public void setAccount_balance(double account_balance) {
        this.account_balance = account_balance;
    }

    public String getCustomer_name() {
        return this.customer_name;
    }

    public void setCustomer_name(String customer_name) {
        this.customer_name = customer_name;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone_number() {
        return this.phone_number;
    }

    public void setPhone_number(String phone_number) {
        this.phone_number = phone_number;
    }



    public class withdraw_fund{

    }



}