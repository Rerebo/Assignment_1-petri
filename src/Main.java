import java.util.Random;

public class Main {
    public static void main(String[] args) {
        PetriDish dish = new PetriDish("67 Lab", 12);
        Random rand = new Random(); // For random events
        // 4 valid microbes and Me(I am a fungus https://en.wikipedia.org/wiki/Spongiforma_squarepantsii)
        dish.add(new Microbe("Amir", "S. squarepantsii", 67, 1));
        dish.add(new Microbe("Little Wand", "Bacillus", 45, 1.5));
        dish.add(new Microbe("Yin Yang", "E.coli", 25, 2));
        dish.add(new Microbe("Twisted Grain", "Streptococcus", 40, 2));
        dish.add(new Microbe("Black Death", "Yersinia pestis", 80, 0.8));

        // 1 microbe with invalid values. It should default prolly
        Microbe invalid = new Microbe("", "E.coli", 500, -3);
        System.out.println("Invalid microbe normalized: " + invalid);
        // Decided not to add invalid guy cuz he is chopped or smth

        // Running 10 ticks
        for (int t = 1; t <= 10; t++) {
            System.out.println();
            if(Math.random()<=0.1){ // 10% random event also less feeding overall
                System.out.println("||| Random Feeding time for all microbes (+30 energy)! |||");
                dish.feedAll(30);

            } else if (Math.random() <= 0.3) {
                int choice = rand.nextInt(dish.getCount());
                String chosenName = dish.get(choice).getName();
                int foodAmount = rand.nextInt(40) + 1;
                dish.feedOne(foodAmount, choice); // Random cells gets fed
                System.out.printf("||| Random Feeding time for microbe %s (+%d energy)! |||",chosenName,foodAmount);
            }
            else if (Math.random() <= 0.05){
                int allRandom = rand.nextInt(60)+1;
                dish.feedAll(allRandom);
                System.out.printf("||| Random Feeding time for all microbes (+%d energy)! |||",allRandom);
            }
            if (t == 5 || t == 6) {
                System.out.println("||| Feeding time for all microbes (+15 energy) |||");
                dish.feedAll(10);
            }

            int daughters = dish.tick();
            System.out.println("\nDaughters added this tick: " + daughters);
            dish.printReport();

            int removed = dish.removeDead();
            if (removed > 0) {
                System.out.println("Removed dead microbes: " + removed);
            }
        }

        // Final summary
        System.out.println("\n||| Final Summary |||");
        System.out.println("Dish: " + dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.printf("Average energy: %.1f%n", dish.averageEnergy());
    }
}