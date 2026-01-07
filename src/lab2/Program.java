package lab2;

import java.util.Scanner;

public class Program
{
    public static String GetResult(int userInput)
    {
        if(userInput < 0){
            return "Invalid input";
        }
        else if(userInput < 50) {
            return "Fail";
        } else if (userInput >= 50 && userInput <= 60) { // can simplify to just if(userInput <= 60) kept like this to show use of operator
            return "Pass";
        } else if (userInput > 60 && userInput <= 70) {
            return "Merit";
        } else if (userInput > 70  && userInput <= 100) {
            return "Distinction";
        } else {
            return "Invalid input";
        }
    }
    public static void main(String[] args)
    {
        while (true){
            Scanner getInput = new Scanner(System.in);
            System.out.println("Enter Score");
            int gotScore = getInput.nextInt();
            System.out.println(GetResult(gotScore));
        }
    }
}
