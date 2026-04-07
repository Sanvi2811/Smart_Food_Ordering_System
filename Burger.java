

public class Burger implements FoodItem {
    public String getDescription() {
        return "Veg Burger";
    }

    public double getCost() {
        return 120.0;
    }
    @Override
    public FoodCategory getCategory() {
    return FoodCategory.BURGER;
    }
}
