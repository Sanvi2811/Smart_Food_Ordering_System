public class Cheese extends FoodDecorator {

    public Cheese(FoodItem item) {
        super(item);
    }

    @Override
    public String getDescription(){
        return super.getDescription() + ", with  extra cheese";
    }
    
    @Override
    public double getCost(){
        return super.getCost() + 40;
    }
}
