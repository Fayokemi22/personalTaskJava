public class DayFour {
    static void greet(){
        System.out.println("Welcome to Java");
    }
    static void introduce( String name){
        System.out.println("My name is " + name );
    }
    static int addNumbers(int a, int b){
        return a+b;
    }
    public static void main(String[] args) {
        greet();
        introduce("Fayokemi");
        int result = addNumbers(3,1);
        System.out.println(result);
    }
}
