import java.util.Scanner;


public class Main {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args){

        //Welcome message

        System.out.println("****************************************************");
        System.out.println("************* Welcome To Central Bank **************");
        System.out.println("****************************************************\n\n");
        //Variables declaration





        double balance = 0.00;
        boolean exit = false;
        int choice = 0;
        String accountName = "user";

        while (accountName.equals("user")){
            System.out.println("You need an account to get access to the bank features");
            System.out.print("do you want to create new account or already have an account (Y/N) : ");
            char choiceAcc = scanner.nextLine().toLowerCase().charAt(0);
            if (choiceAcc == 'y'){
                accountName = accountCreation(balance);
                System.out.println("welcome Mr/Mrs " + accountName);

            }
            else if (choiceAcc == 'n'){
                System.out.println("Enter your account name : ");
                String name = scanner.nextLine().trim();
                Bank accBal = new Bank();
                accountName = signin(name);
                balance = accBal.findBalance(name);

            }
            else{
                System.out.println("Please enter valid choice ");
            }
        //UserInput
        while (!exit && !accountName.equals("user")){
            System.out.println("\n\n");
            System.out.printf("Hello %s\nplease choose wanted action by choosing the number of the action.\n", accountName);
            System.out.println("1.Check your account info");
            System.out.println("2.Deposit an amount of money");
            System.out.println("3.Withdraw an amount of money");
            System.out.println("4.Check your current balance");
//            System.out.println("5.Check the history of your Transaction");
            System.out.println("6.Exit");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice){
                case 1 -> accountDetails(accountName);
                case 2 -> Deposition(accountName, balance) ;
                case 3 -> withdraw(accountName, balance);
                case 4 -> checkBalance(accountName);
//                case 5 -> TransactionHistory();
                case 5 -> exit = true;
                default -> System.out.println("Please Enter a valid choice");
            }

        }
        //Account Creation

        }
        //Deposit

        //Withdraw

        //Check balance

        //Transaction History

        //Save and Load data from file
    }

    //Method declaration
    static public String signin(String accName){

        Bank bank = new Bank();
        if(!bank.accountExistance(accName) == true){
            System.out.println("Account doesnt exist!");
            accName = "user";
        }
        return accName;
    }



    static public String accountCreation(double balance){

        String password = "";

       System.out.println("Please Enter your account name :");
       String name=scanner.nextLine();

       while (password.length() <8){
         System.out.println("Please Enter your Password :");
         password = scanner.nextLine();


    if (password.length() < 8){
        System.out.println("enter valid password");

    }
       }

        System.out.println("Please Enter your balance starter :");
        balance = scanner.nextDouble();
       Account newAccount = new Account(name,password,balance);
       Bank bank = new Bank(newAccount);
        bank.addAccountToFile(balance);

       return newAccount.getName();
   }



   static public void  accountDetails(String nameAcc){

    Bank bankSrch = new Bank(nameAcc);
       System.out.println("your username is  "+ bankSrch.findAcc(nameAcc));
   }


    static public void Deposition(String accName,double depoBalance){
        Bank bankDepo = new Bank(accName);

        System.out.println("Enter the amount of money you want to deposit: ");
        double newDepo = scanner.nextDouble();

        bankDepo.depositeBalance(accName, depoBalance, newDepo);

    }


    static public void withdraw(String accName, double withBalance){
        Bank bankWith = new Bank(accName);
        double newWith = 0.0;
       do{
            System.out.println("Enter the amount of money you want to withdraw: ");
             newWith = scanner.nextDouble();
            if (withBalance < newWith){
                System.out.println("Error! Your balance is :$"+ withBalance + " Enter valid amount of money!") ;
            }
        }
       while (withBalance < newWith);


        bankWith.withdrawBalance(accName, withBalance, newWith);
    }


    static public void checkBalance(String accName){

        Bank bank = new Bank();
        System.out.println("Your current balance is : " + bank.findBalance(" " + accName + " "));


    }


    static public void TransactionHistory(){

    }
}
