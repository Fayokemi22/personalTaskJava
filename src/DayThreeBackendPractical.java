public class DayThreeBackendPractical {
    public static void main(String[] args) {
        int [] scores = {70,85,90,65,80};

        for(int index = 0; index < scores.length; index++){
            System.out.println(scores[index]);
        }
        System.out.println("Score at index 2 = "+ scores[2]);

        String name = "Fayokemi";
        System.out.println(name.toUpperCase());
        System.out.println(name.length());
        System.out.println(name.charAt(0));

        scores[0] = 95;
        System.out.println("Score at index 0 = "+ scores[0]);

    }
}
