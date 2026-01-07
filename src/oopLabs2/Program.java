package oopLabs2;

public class Program {
    public static void main(String[] args){
//        Account accountOne = new Account(32, "John Smith", 32.50);
//        Account accountTwo = new Account(47, "Jane Doe", 82.92);
//        Account accountThree = new Account(62, "Dave", 0.72);
//
//        Account[] accounts = {accountOne, accountTwo, accountThree};
//
//        for (Account account: accounts){
//            System.out.println("\n" + account.getDetails());
//        }
//        Account myAccount = new Account(2, "Jacob", 100);
//        myAccount.AddInterest();
//        Account partnerAccount = myAccount;
//        partnerAccount.AddInterest();
//        processAccount(myAccount);
//
//        System.out.println(myAccount.getDetails());

        Bank bank = new Bank();
        Account accountOne = bank.addAccount("John", 32.50f);
        Account accountTwo = bank.addAccount("Jane", 82.92f);
        Account accountThree = bank.addAccount("Dave", 0.72f);
        if (bank.addAccount("bob", 0.0f) == null){
            System.out.println("account 4 null");
        }

        // Check accounts added
        Account[] accounts = {accountOne, accountTwo, accountThree};
        for (Account account: accounts){
            System.out.println("\n" + account.getDetails());
        }

        if(bank.getAccount("bob") == null){
            System.out.println("Could not find account");
        }





    }

    public static void incInt(int x){
        x++;
    }

    public static void processAccount(Account acc){
        acc.AddInterest();
    }
}
