public class Fries implements FoodItem {
    public String getDescription() {
        return "French Fries";
    }

    public double getCost() {
        return 90.0;
    }
    @Override
    public FoodCategory getCategory() {
    return FoodCategory.FRIES;
    }
}