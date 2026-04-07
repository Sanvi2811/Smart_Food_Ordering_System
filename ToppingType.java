public enum ToppingType {
    TOMATO("Tomato", 10),
    CORN("Corn", 15),
    CAPSICUM("Capsicum", 12),
    OLIVES("Olives", 25),
    JALAPENO("Jalapeno", 20),
    PANEER("Paneer", 30);

    private String name;
    private double cost;

    ToppingType(String name, double cost) {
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