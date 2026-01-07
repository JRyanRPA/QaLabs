package oopLab;

import java.util.ArrayList;

public class TransactionLogger {

    private ArrayList<String> receipts;

    public TransactionLogger(){
        receipts = new ArrayList<>();
    }

    public void addTransaction(String transaction){
        receipts.add(transaction);
    }

    public void outputTransactions(){
        for(String receipt: receipts){
            System.out.println(receipt);
        }
    }

}
