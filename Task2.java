import java.util.Random;

public class Task2 {

    public static void main(String[] args) {

        Random random = new Random();

        int randomNumberSoni = random.nextInt(100) + 1;

        System.out.println("Generated random number: " + randomNumberSoni);

        if (randomNumberSoni % 2 == 0) {
            System.out.println("The number is EVEN");
        } else {
            System.out.println("The number is ODD");
        }
    }
}