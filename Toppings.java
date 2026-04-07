public class Toppings extends FoodDecorator {

    private ToppingType topping;

    public Toppings(FoodItem item, ToppingType topping) {
        super(item);
        this.topping = topping;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", " + topping.getName();
    }

    @Override
    public double getCost() {
        return super.getCost() + topping.getCost();
    }
}