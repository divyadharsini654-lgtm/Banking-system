public class Account {
    private int accountNo;
    private String accountHolderName;
    private double balance;
    public Account(int accountNo,String accountHolderName,double balance){
        this.accountNo=accountNo;
        this.accountHolderName=accountHolderName;
        this.balance=balance;
    }
    public void setAccountNo(int accountNo){
        this.accountNo=accountNo;
    }
    public void setAccountHolder(String accountHolderName){
        this.accountHolderName=accountHolderName;
    }
    public void setBalance(double balance){
        this.balance=balance;
    }
    public int getAccountNo(){
        return accountNo;
    }
    public String getAccountHolderName(){
        return accountHolderName;
    }
    public double getBalance(){
        return balance;
    }
    public void display(){
        System.out.println("Account No:"+accountNo);
        System.out.println("Account Holder Name: "+accountHolderName);
        System.out.println("Balance: "+balance);
    }
}