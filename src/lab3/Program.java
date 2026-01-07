package lab3;

import java.util.Scanner;

public class Program {
    // need to learn how to make a constructor for program so utils can be used without declaring it per method

    public static void lunchQueue(){
        Utils utils = new Utils();
        String mainCourse = utils.getString("What main dish would you like? (Fish, Burgers, or Veg)");
        if (!mainCourse.equalsIgnoreCase("fish") && !mainCourse.equalsIgnoreCase("burgers") && !mainCourse.equalsIgnoreCase("veg")){
            System.out.println("Invalid selection");
            return;
        }
        int potatoCount = utils.getInt("How many roast potatoes would you like?");
        int sproutCount = utils.getInt("How many sprouts would you like?");
        System.out.println("You have selected: " + mainCourse + " with " + potatoCount + " roast potatoes and " + sproutCount + " sprouts");
    }

    public static void convertStonesToPounds(int pounds){
        int totalWeightStone = pounds/14;
        if (totalWeightStone % 14 >= 7){
            totalWeightStone++;
        }
        System.out.println("You weigh " + pounds + " pounds which is " + totalWeightStone + " stones.");
    }

    public static void convertKgsToStonesPounds(int kg){
        double gotWeightPounds = kg * 2.20462;
        int intWeightPounds = ((int) gotWeightPounds);
        System.out.println(intWeightPounds);
        convertStonesToPounds(intWeightPounds);
    }

    public static void main(String[] args){
        Utils utils = new Utils();
        lunchQueue();
        //convertStonesToPounds(utils.getInt("How much do you weigh in pounds?"));
        //convertKgsToStonesPounds(utils.getInt("How much do you weigh (kg)?"));
    }
}
