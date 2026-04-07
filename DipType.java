public enum DipType {
    MAYO("Mayo", 20),
    SPICY_MAYO("Spicy Mayo", 25),
    CHEESE_DIP("Cheese Dip", 30);

    private String name;
    private double cost;

    DipType(String name, double cost) {
        this.name = name;
        this.cost = cost;
    }

    public String getName() {
        return name;
    }

    public double getCost() {
        return cost;
    }
}