package ClassesChallenge;


public class Main {
    public static void main(String[] args) {
        Account myAccount = new Account();
        myAccount.setAccount_number("R50709034988");
        myAccount.setAccount_balance(2000);
        myAccount.setCustomer_name("Mary mars");
        myAccount.setEmail("mary@gmail.com");
        myAccount.setPhone_number("((01) 50060499)");

        myAccount.withdrawalFunds(100.0);
        myAccount.depositFunds(250);
        myAccount.withdrawalFunds(100);
        myAccount.withdrawalFunds(2050);

        
    }
}
