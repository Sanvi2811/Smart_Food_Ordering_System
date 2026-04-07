public enum FriesType {
    PERI_PERI("Peri Peri", 15),
    CHEESE_POWDER("Cheese Powder", 20);

    private String name;
    private double cost;

    FriesType(String name, double cost) {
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