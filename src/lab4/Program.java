package lab4;

public class Program {

    public static int findSum(int[] numbers){
       int total = 0;
       for(int number: numbers){
           total += number;
       }

       return total;
    }

    public static int findMean(int[] numbers){
        int gotSum = findSum(numbers);
        int gotMean = gotSum / numbers.length;

        // Check for rounding
        if ((gotSum % numbers.length) > (numbers.length / 2)){
            gotMean++;
        }
        return gotMean;
    }

    public static int findMin(int[] numbers){
        int currentMin = numbers[0];
        for(int number: numbers){
            if (currentMin > number){
                currentMin = number;
            }
        }
        return currentMin;
    }

    public static int findMax(int[] numbers){
        int currentMax = numbers[0];
        for(int number: numbers){
            if (currentMax < number){
                currentMax = number;
            }
        }
        return currentMax;
    }

    public static int findIndex(int[] numbers, int target){
        for(int i = 0; i < numbers.length; i++){
            if(numbers[i] == target){
                return i;
            }
        }
        throw new RuntimeException(); // given the data is already formatted it should never hit this
    }

    public static void main(String[] args) {
        int[] numbers = {1, 3, -5, 7, 0, 4, 6, 8};
        int sum = findSum(numbers);
        int mean = findMean(numbers);
        int min = findMin(numbers);
        int max = findMax(numbers);
        int gotIndex = findIndex(numbers, 0);

        System.out.println("Sum: " + sum);
        System.out.println("Average: " + mean);
        System.out.println("Min: "+ min);
        System.out.println("Max: "+ max);
        System.out.println("Index of 0: "+ gotIndex);
    }
}
