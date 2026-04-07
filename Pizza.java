
public class Pizza implements FoodItem {
    public String getDescription() {
        return "Base Pizza";
    }

    public double getCost() {
        return 200.0;
    }
    @Override
    public FoodCategory getCategory() {
    return FoodCategory.PIZZA;
    }
}
