package oopLabs2;

import java.util.Objects;

public class Bank {

    private Account[] storage = new Account[3];
    private int currentId;


    public Bank(){
        currentId = 0;
    }

    public Account addAccount(String owner, float balance){
        System.out.println("Adding account for: " + owner);
        if(currentId >= 3){
            System.out.println("Account Limit Reached");
            return null;
        }else{
            storage[currentId] = new Account(currentId, owner, balance);
            currentId++;
            return storage[currentId - 1];
        }
    }

    public Account getAccount(String owner){
        for (Account account: storage){
            if (account.getOwner().equals(owner)){
                return account;
            }
        }
        System.out.println("Account for " + owner + " not found");
        return null;
    }
}
