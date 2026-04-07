public class FoodDecorator implements FoodItem {
    protected FoodItem item;

    public FoodDecorator(FoodItem item) {
        this.item = item;
    }

    @Override
    public String getDescription() {
        return item.getDescription();  
    }

    @Override
    public double getCost() {
        return item.getCost();         
    }
    @Override
    public FoodCategory getCategory() {
    return item.getCategory();
    }
}