public class Task3 {

    public static void main(String[] args) {

        int amountOfBricksSoni = 73;
        int containerCapacitySoni = 8;

        System.out.println("Total bricks: " + amountOfBricksSoni);
        System.out.println("Container capacity: " + containerCapacitySoni);

        int fullContainersSoni = amountOfBricksSoni / containerCapacitySoni;

        System.out.println("Full containers: " + fullContainersSoni);

        int remainingBricksSoni = amountOfBricksSoni % containerCapacitySoni;

        System.out.println("Bricks in not full container: " + remainingBricksSoni);

        int totalContainersSoni;

        if (remainingBricksSoni > 0)
            totalContainersSoni = fullContainersSoni + 1;
        else
            totalContainersSoni = fullContainersSoni;

        System.out.println("Total containers needed: " + totalContainersSoni);
    }
}