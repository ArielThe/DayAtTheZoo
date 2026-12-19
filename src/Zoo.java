public class Zoo {
    public static int feedAll(Animal[] animals) {
        int sum = 0;
        System.out.println("\n=== Feeding ===");
        for (Animal a : animals) {
            a.feed();
            sum += a.dailyFoodGrams();
        }

        System.out.println("total food: " + sum + " g");
        return sum;
    }

    public static void startSwimming(Swimmable[] swimmers) {
        System.out.println("\n=== Swimming ===");
        for (Swimmable a : swimmers) {
            a.swim();
        }
    }

    public static void startFlying(Flyable[] flyers) {
        System.out.println("\n=== Flying ===");
        for (Flyable a : flyers) {
            a.fly();
        }
    }
}
