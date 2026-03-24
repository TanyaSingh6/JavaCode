package OOPS;

class Account
{
    //Data security
    private double balance;

    //methods :: public
    public double getBalance(double balance) {        //since the method is double we have to return

        //perform authentication
        boolean result = validate("Khushi","Khushi123");


       //withdrawing the money
        if(result==true)
        {
            this.balance = this.balance - balance;
            return balance;

        }
        else{
            //throw a meaningful message to the user
            System.out.println("Invalid username/password try again....");

        }
        return 0.0;
    }

    //methods :: public
    public void setBalance(double balance) {

        //perform authentication
        boolean result = validate("Khushi","Khushi123");

        if(result == true)
        {
            //depositing the money
            this.balance = this.balance + balance;
            System.out.println("Credit to the account");
        }
        else{
            //throw a meaningful message to the user
            System.out.println("Invalid username/password try again....");
        }
    }

    //methods :: private
    private boolean validate(String userName,String password)
    {
        //login for authentication
        return userName.equalsIgnoreCase("Khushi") && password.equals("Khushi123") ? true : false;    //Credit to the account --- because the passwoed is same
    }
}
public class TestApp {
    public static void main(String[] args)
    {
        Account acc  = new Account();
        acc.setBalance(1000.0);
        double balance = acc.getBalance(500.0);
        System.out.println("Withdrawing :: "+ balance + "Amount");
    }
}
//Credit to the account
//Withdrawing :: 500.0Amount
