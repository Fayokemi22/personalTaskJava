public class Main {
    public static void main(String[] args) {
        Student studentOne = new Student("Ada", 21);
        studentOne.study();
        System.out.println(studentOne.age);

        Student studentTwo = new Student("John", 24);
        studentTwo.study();
        System.out.println(studentTwo.age);
    }
}
