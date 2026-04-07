public class Main {
    public static void main(String[] args) {
        FoodFactory factory = new FoodFactory();

        // ===================== PIZZA =====================
        FoodItem pizza = factory.createFood("pizza");

        System.out.println("---- Base Pizza ----");
        System.out.println(pizza.getDescription());
        System.out.println(pizza.getCost());

        // Decorate Pizza
        if (pizza.getCategory() == FoodCategory.PIZZA) {
            pizza = new Cheese(pizza);
            pizza = new Toppings(pizza, ToppingType.OLIVES);
            pizza = new Toppings(pizza, ToppingType.CORN);
        }

        System.out.println("\n---- Decorated Pizza ----");
        System.out.println(pizza.getDescription());
        System.out.println(pizza.getCost());


        // ===================== BURGER =====================
        FoodItem burger = factory.createFood("burger");

        if (burger.getCategory() == FoodCategory.BURGER) {
            burger = new Cheese(burger);
            burger = new Dips(burger, DipType.MAYO);
            burger = new Dips(burger, DipType.SPICY_MAYO);
        }

        System.out.println("\n---- Decorated Burger ----");
        System.out.println(burger.getDescription());
        System.out.println(burger.getCost());


        // ===================== FRIES =====================
        FoodItem fries = factory.createFood("fries");

        if (fries.getCategory() == FoodCategory.FRIES) {
            fries = new FriesAddOn(fries, FriesType.PERI_PERI);
            fries = new FriesAddOn(fries, FriesType.CHEESE_POWDER);
        }

        System.out.println("\n---- Decorated Fries ----");
        System.out.println(fries.getDescription());
        System.out.println(fries.getCost());


        // ===================== DRINK =====================
        FoodItem drink = factory.createFood("coke");

        System.out.println("\n---- Drink (No Decorator) ----");
        System.out.println(drink.getDescription());
        System.out.println(drink.getCost());
    }
}
    
