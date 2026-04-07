public class FriesAddOn extends FoodDecorator {

    private FriesType friesType;

    public FriesAddOn(FoodItem item, FriesType friesType) {
        super(item);
        this.friesType = friesType;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", " + friesType.getName();
    }

    @Override
    public double getCost() {
        return super.getCost() + friesType.getCost();
    }
}