public class DayTwoPractice {
    public static void main(String[] args) {
        int age = 25;
        int score = 85;
        int numberOne = 10;
        int numberTwo = 2;
        System.out.println(numberOne + numberTwo);
        System.out.println(numberOne - numberTwo);
        System.out.println(numberOne * numberTwo);
        if (age >= 18) {
            System.out.println("true");
        }
        if (score == 50) {
            System.out.println("true");
        } else if (score >= 70) {
            System.out.println("Grade A");
        } else if (score >= 50 && score <= 69) {
            System.out.println("Grade C");
        } else {
            System.out.println("failed");

        }


    }
}
