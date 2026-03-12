public class task1 {


    static float earthWeightSoni;
    static float marsGravitySoni;
    static float marsWeightSoni;

    public static void main(String[] args) {

        earthWeightSoni = 70f;
        marsGravitySoni = 0.38f;

        System.out.println("Earth weight: " + earthWeightSoni);

        marsWeightSoni = earthWeightSoni * marsGravitySoni;

        System.out.println("Mars weight using float: " + marsWeightSoni);

        double marsWeightDoubleSoni = marsWeightSoni;

        System.out.printf("Mars weight as double (4 decimals): %.4f\n", marsWeightDoubleSoni);

        int marsWeightIntSoni = (int) marsWeightDoubleSoni;

        System.out.println("Converted double to int: " + marsWeightIntSoni);

        char marsWeightCharSoni = (char) marsWeightIntSoni;

        System.out.println("Converted int to char: " + marsWeightCharSoni);

        int resultSoni = marsWeightCharSoni + 5;

        System.out.println("Result after math operation on char: " + resultSoni);
    }
}