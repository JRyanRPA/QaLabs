package oopLab;

import java.util.Scanner;

public class GetDetails {

    private Scanner scanner;

    public GetDetails(){
        scanner = new Scanner(System.in);
    }

    public String getString(String prompt){
        System.out.println(prompt);
        return scanner.next();
    }

    public double getDouble(String prompt){
        System.out.println(prompt);
        return scanner.nextDouble();
    }

    public int getInt(String prompt){
        System.out.println(prompt);
        return scanner.nextInt();
    }

    public boolean getBool(String prompt){
        System.out.println(prompt);
        return scanner.nextBoolean();
    }
}
