public class Main {

    public static void main(String[] args) {
        Animal[] animals = {
                new Lion("Leo", 120),
                new Duck("Sunny", 2, 80),
                new Penguin("Pip", 12, 70),
                new Eagle("Sky", 5, 190),
                new Dolphin("Coral", 150),
                new Duck("Rio", 3, 95),
                new Duck("Max", 2, 85)
        };
        Swimmable[] swimmers = new Swimmable[5];
        Flyable[] flyers= new Flyable[4];

        int i = 0, j = 0;
        for (Animal a : animals) {
            if (a instanceof Swimmable) {
                swimmers[i] = (Swimmable) a;
                i++;
            }
            if (a instanceof Flyable) {
                flyers[j] = (Flyable) a;
                j++;
            }
        }

        Zoo.feedAll(animals);
        Zoo.startSwimming(swimmers);
        Zoo.startFlying(flyers);
    }
}