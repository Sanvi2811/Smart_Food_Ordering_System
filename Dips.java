public class Dips extends FoodDecorator {

    private DipType dip;

    public Dips(FoodItem item, DipType dip) {
        super(item);
        this.dip = dip;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", " + dip.getName();
    }

    @Override
    public double getCost() {
        return super.getCost() + dip.getCost();
    }
}