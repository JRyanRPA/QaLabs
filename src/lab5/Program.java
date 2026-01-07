package lab5;

public class Program {

    public static String getGrade(int mark){
        if(mark < 0){
            return "Invalid input";
        }
        else if(mark < 50) {
            return "Fail";
        } else if (mark <= 60) {
            return "Pass";
        } else if (mark <= 70) {
            return "Merit";
        } else if (mark <= 100) {
            return "Distinction";
        } else {
            return "Invalid input";
        }
    }

    public static void main(String[] args){
        String gotGrade;
        String[] students = {"Amy", "Asad", "Davey", "Hollie", "Taj"};
        int[] marks = {84, 72, 68, 54, 5};

        for(int i = 0; i < students.length; i++){
            gotGrade = getGrade(marks[i]);
            System.out.println(students[i] + " got " + marks[i] + " graded at a " + gotGrade);
        }
    }
}
