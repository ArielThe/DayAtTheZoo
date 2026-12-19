public class Dolphin extends Animal implements Swimmable{
    public Dolphin (String name, int weightKg) {
        super(name, weightKg);
    }
    public int dailyFoodGrams() {
        return getWeightKg() * 60;
    }

    public void swim() {
        System.out.println(getName() + " dives underwater");
    }
}
