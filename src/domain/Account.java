package domain;

public class Account {
    private String accountNumber;
    private String cusomerId;
    private double balance;
    private String accountType;

   public Account(String accountNumber, String customerId, double balance, String accountType)
    {
      this.accountNumber=accountNumber;
        this.cusomerId= customerId;
        this.balance= balance;
        this.accountType=accountType;


    }



}
