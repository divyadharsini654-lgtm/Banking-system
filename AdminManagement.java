import java.util.ArrayList;

public class AdminManagement {
    private ArrayList<Account> Accounts;
    public AdminManagement(ArrayList<Account> Accounts){
        this.Accounts=Accounts;
    }
    public void createAccount(Account account){
        Accounts.add(account);
        System.out.println("Account Created Successfully");
    }
    public void viewAllAccounts(){
        if(Accounts.isEmpty()){
            System.out.println("No Accounts are available.");
        }
        else{
            for(Account account:Accounts){
                System.out.println("Account Number: "+account.getAccountNo());
                System.out.println("Account Holder Name: "+account.getAccountHolderName());
                System.out.println("Account Balance: "+account.getBalance());
            }
        }
    }
    public void searchAccount(int accountNo){
        for(Account account:Accounts){
            if(account.getAccountNo()==accountNo){
                System.out.println("Account Found");
                account.display();
                return;
            }
        }
        System.out.println("Account not Found");
    }
    public void deleteAccount(int accountNo){
        for(int i=0;i<Accounts.size();i++){
            if(Accounts.get(i).getAccountNo()==accountNo){
                Accounts.remove(i);
                System.out.println("Account Deleted Successfully.");
                return;
            }
        }
        System.out.println("Account not Found");
    }
    public void totalAccount(){
        System.out.println("The Total Accounts are "+Accounts.size());
    }
}
