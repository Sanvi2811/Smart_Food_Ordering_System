

public class Drink implements FoodItem{
    public String getDescription() {
        return "Cold Drink";
    }

    public double getCost() {
        return 50.0;
    }
    @Override
    public FoodCategory getCategory() {
    return FoodCategory.DRINK;
    }
}
