package oopLabs2;

public class Account {

    private int id;
    private String owner;
    private float balance;

    public Account(int id, String owner, float balance){
        this.id = id;
        this.owner = owner;
        this.balance = balance;
    }

    public int getId() {
        return id;
    }

    public String getOwner() {
        return owner;
    }

    public float getBalance() {
        return balance;
    }

    public void Deposit(float amount){
        if (amount < 0) {
            System.out.println("Deposit amount must be greater than zero.");
        }else{
            balance += amount;
        }
    }

    public void Withdraw(float amount){
        if (amount > balance){
            System.out.println("You do not have enough money for this transaction");
        }else{
            balance -= amount;
        }
    }

    public String getDetails(){
        return "ID: " + id + "\nOwner: " + owner + "\nBalance: " + balance;
    }

    public void AddInterest(){
        balance = balance * 1.025f;
    }
}
