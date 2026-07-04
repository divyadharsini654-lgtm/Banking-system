import java.util.ArrayList;
public class UserManagement{
    private ArrayList<Account> Accounts;
    public UserManagement(ArrayList<Account> Accounts){
        this.Accounts=Accounts;
    }
    public boolean Verify(int accountNo){
        for(Account account:Accounts){
            if(account.getAccountNo()==accountNo){
                return true;
            }
        }
        return false;
    }
    public void depositMoney(int accountNo,double amount){
        if(amount>0){
            for(Account account:Accounts){
                if(account.getAccountNo()==accountNo){
                    account.setBalance(account.getBalance()+amount);
                    System.out.println("Amount deposited Successfully.");
                    System.out.println("Current Balance: "+account.getBalance());
                }
            }
        }
        else{
            System.out.println("Enter the valid Amount.");
        }
    }
    public void withdrawMoney(int accountNo,double amount){
        if(amount>0){
            for(Account account:Accounts){
                if(account.getAccountNo()==accountNo){
                    if(account.getBalance()>=amount){
                        account.setBalance(account.getBalance()-amount);
                        System.out.println("Amount withdrawn Successfully");
                        System.out.println("Current Balance: "+account.getBalance());
                    }
                    else{
                        System.out.println("Current Balance: "+account.getBalance());
                        System.out.println("Insufficient Amount.");
                    }
                }
            }
        }
        else{
            System.out.println("Enter the valid Amount.");
        }
    }
    private ArrayList<String> TransactionHistory=new ArrayList<>();
    public void transferMoney(int senderaccountNo,int receiveraccountNo,double amount){
        if(amount>0){
            for(Account sender:Accounts){
                if(sender.getAccountNo()==senderaccountNo){
                    if(sender.getBalance()>=amount){
                        sender.setBalance(sender.getBalance()-amount);
                        System.out.println("Current Balance for Sender: "+sender.getBalance());
                        for(Account receiver:Accounts){
                            if(receiver.getAccountNo()==receiveraccountNo){
                                receiver.setBalance(receiver.getBalance()+amount);
                                System.out.println("Current Balance for Receiver: "+receiver.getBalance());
                            }
                        }
                        System.out.println("Amount transferred Successfully.");
                        String Transaction=senderaccountNo+" "+" "+receiveraccountNo+" "+amount;
                        TransactionHistory.add(Transaction);
                        break;
                    }
                    else{
                        System.out.println("Amount Insufficient.");
                        break;
                    }
                }
            }
        }
        else{
            System.out.println("Enter the valid Amount.");
        }
    }
    public void viewAccountDetails(int accountNo){
        for(Account account:Accounts){
            if(account.getAccountNo()==accountNo){
                account.display();
            }
        }
    }
    public void transactionHistory(int accountNo){
        if(!TransactionHistory.isEmpty()){
            System.out.println("Transaction History");
            for(String history:TransactionHistory){
                System.out.println(history);
            }
        }
        else{
            System.out.println("No History Available.");
        }
    }
}