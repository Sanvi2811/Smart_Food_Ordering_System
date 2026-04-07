
public class FoodFactory {
    public FoodItem createFood(String type) {

        if (type == null) {
            return null;
        }

        if (type.equalsIgnoreCase("pizza")) {
            return new Pizza();
        } else if (type.equalsIgnoreCase("burger")) {
            return new Burger();
        } else if (type.equalsIgnoreCase("drink")) {
            return new Drink();
        }
        else if(type.equalsIgnoreCase("fries")){
        return new Fries();
        }

        return null; 
    }
}
