public class Main {
    public static void main(String[] args) {
        Student studentOne = new Student();
        studentOne.name = "Kemi";
        studentOne.age = 25;
        studentOne.study();
        System.out.println(studentOne.age);

        Student studentTwo = new Student();
        studentTwo.name = "Kemisola";
        studentTwo.age = 25;
        studentTwo.study();
        System.out.println(studentTwo.age);
    }
}
