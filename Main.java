import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        ArrayList<Account> Accounts=new ArrayList<>();
        while(true){
            System.out.println("Banking System");
            System.out.println("1.Admin Login");
            System.out.println("2.User Login");
            System.out.println("3.Exit");
            System.out.println();
            System.out.println("Choose the role");
            int role=sc.nextInt();
            switch (role) {
                case 1:
                    System.out.println("Enter Usernname");
                    String username=sc.next();
                    if(username.equals("Admin")){
                        System.out.println("Enter Password");
                        String password=sc.next();
                        if(password.equals("admin@123")){
                            System.out.println("Admin Logged in Successfully.");
                            AdminManagement admin=new AdminManagement(Accounts);
                            int choice;
                            do{
                                System.out.println();
                                System.out.println("Admin Menu");
                                System.out.println("1.Create Account");
                                System.out.println("2.View all Accounts");
                                System.out.println("3.Search Account");
                                System.out.println("4.Delete Account");
                                System.out.println("5.Total Account");
                                System.out.println("6.Logout");
                                System.out.println();
                                System.out.println("Enter your choice");
                                choice=sc.nextInt();
                                switch(choice){
                                    case 1:
                                        System.out.println("Enter the Account Number");
                                        int accountNo=sc.nextInt();
                                        System.out.println("Enter the Account Holder Name");
                                        String accountHolderName=sc.next();
                                        admin.createAccount(new Account(accountNo,accountHolderName,0));
                                        break;
                                    case 2:
                                        admin.viewAllAccounts();
                                        break;
                                    case 3:
                                        System.out.println("Enter the Account Number");
                                        accountNo=sc.nextInt();
                                        admin.searchAccount(accountNo);
                                        break;
                                    case 4:
                                        System.out.println("Enter the Account Number");
                                        accountNo=sc.nextInt();
                                        admin.deleteAccount(accountNo);
                                        break;
                                    case 5:
                                        admin.totalAccount();
                                        break;
                                    case 6:
                                        System.out.println("LogOut Successfully");
                                        System.out.println();
                                        break;
                                    default:
                                        System.out.println("Invalid Choice");
                                }
                            }
                            while(choice!=6);
                        }
                        else{
                            System.out.println("Invalid Password.");
                        }
                    }
                    else{
                        System.out.println("Invalid Username.");
                    }
                    break;
                case 2:
                    UserManagement user=new UserManagement(Accounts);
                    System.out.println("Enter the Account Number");
                    int accountNo=sc.nextInt();
                    if(user.Verify(accountNo)){
                        System.out.println("User Account Verified Successfully.");
                        int choice;
                        do{
                            System.out.println();
                            System.out.println("User Menu");
                            System.out.println("1.Deposit Money");
                            System.out.println("2.Withdraw Money");
                            System.out.println("3.Transfer Money");
                            System.out.println("4.View Account Details");
                            System.out.println("5.Transaction History");
                            System.out.println("6.Logout");
                            System.out.println();
                            System.out.println("Enter your choice");
                            choice=sc.nextInt();
                            switch(choice){
                                case 1:
                                    System.out.println("Enter the Deposit Amount");
                                    double amount=sc.nextDouble();
                                    user.depositMoney(accountNo,amount);
                                    break;
                                case 2:
                                    System.out.println("Enter the Withdraw Amount");
                                    amount=sc.nextDouble();
                                    user.withdrawMoney(accountNo,amount);
                                    break;
                                case 3:
                                    System.out.println("Enter the Receiver Account Number");
                                    int receiveraccountNo=sc.nextInt();
                                    if(user.Verify(receiveraccountNo)){
                                        System.out.println("Enter the amount to send");
                                        amount=sc.nextDouble();
                                        user.transferMoney(accountNo,receiveraccountNo,amount);
                                    }
                                    else{
                                        System.out.println("Receiver Not Found.");
                                    }
                                    break;
                                case 4:
                                    user.viewAccountDetails(accountNo);
                                    break;
                                case 5:
                                    user.transactionHistory(accountNo);
                                    break;
                                case 6:
                                    System.out.println("LogOut Successfully");
                                    System.out.println();
                                    break;
                                default:
                                    System.out.println("Invalid Choice");
                            }
                        }
                        while(choice!=6);
                    }
                    else{
                        System.out.println("Invalid Username or Invalid Password.");
                    }
                    break;
                case 3:
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}

