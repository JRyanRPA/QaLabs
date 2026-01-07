package oopLab;
import java.util.Scanner;

public class Program {

    public static Customer newCustomer(){
        GetDetails getDetails = new GetDetails();
        String name = getDetails.getString("> Enter Customer Name: ");
        int age = getDetails.getInt("> Enter Customer Age: ");
        boolean isVip = getDetails.getBool("> Is the customer a VIP? ");

        return new Customer(name, age, isVip);
    }

    public static Currency newCurrency(){
        GetDetails getDetails = new GetDetails();
        String name = getDetails.getString("> Enter Currency Name: ");
        double rateToGBP = getDetails.getDouble("> Enter Exchange Rate: ");

        return new Currency(name, rateToGBP);
    }


    public static void main(String[] args){
//        Customer customer = new Customer("Jacob", 26, false);
//        Currency currency = new Currency("Euros", 0.87);
//
//        ExchangeTransaction exchangeTransaction = new ExchangeTransaction(customer, currency, 100);
//        exchangeTransaction.processTransaction();

        boolean willContinue = true;
        GetDetails getDetails = new GetDetails();

        while (willContinue){}

    }
}
