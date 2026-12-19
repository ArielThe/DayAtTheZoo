public class Lion extends Animal {

    public Lion (String name, int weightKg) {
        super(name, weightKg);
    }
    public int dailyFoodGrams() {
        return getWeightKg() * 50;
    }
}
