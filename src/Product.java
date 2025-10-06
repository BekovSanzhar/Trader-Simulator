public class Product {
    private String name;
    private double weight;
    private String type;
    private String quality;
    private double cost;

    public Product(String name, double weight, String type, String quality, double cost) {
        this.name = name;
        this.weight = weight;
        this.type = type;
        this.quality = quality;
        this.cost = cost;
    }

    public String getName() {
        return this.name;
    }

    public double getWeight() {
        return weight;
    }

    public String getType() {
        return type;
    }

    public String getQuality() {
        return quality;
    }

    public double getCost() {
        return cost;
    }
}
