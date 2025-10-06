import Enums.Cities;
import Enums.ProductQualities;
import Enums.ProductsName;

import java.util.Random;

public class Trader {
    private final int BASE_PRICE = 50;

    private Wagon wagon;
    private Cities currentCity;
    private Cities nextCity;
    private int currentDistance;
    private double money;
    private Product product;
    private Random random;

    public Trader(Cities city, double money) {
        this.wagon = new Wagon(100, 0, 5);
        this.currentCity = city;
        this.money = money;
        this.random = new Random();
    }

    public void startTrading() {
        while (canTrade()) {
            this.pickRandomCity();
            this.pickRandomDistance();
            this.pickRandomProduct();
            this.buyProduct();
        }

        System.out.println("Торговец не может торговать");
    }

    private boolean canTrade() {
        double estimatedPrice = this.BASE_PRICE + this.random.nextInt(100);
        double estimatedWeight = this.product.getWeight();
        double freeSpace = this.wagon.getCapacity() - this.wagon.getCurrentWeight();

        boolean hasMoney = this.money >= estimatedPrice;
        boolean hasSpace = freeSpace >= estimatedWeight;

        return hasMoney && hasSpace;
    }

    private void pickRandomCity() {
        Cities[] cities = Cities.values();
        Cities newCity;

        do {
            newCity = cities[this.random.nextInt(cities.length)];
        } while (newCity == this.currentCity);

        this.nextCity = newCity;
        System.out.println("Следующий город: " + this.nextCity);
    }

    private void pickRandomDistance() {
        int min = 50;
        int max = 100;
        this.currentDistance = this.random.nextInt(max - min + 1) + min;
        System.out.println("Расстояние до города " + this.nextCity + ": " + this.currentDistance + " км");
    }

    private void pickRandomProduct() {
        ProductsName[] allProducts = ProductsName.values();
        ProductsName randomProduct = allProducts[this.random.nextInt(allProducts.length)];

        ProductQualities[] qualities = ProductQualities.values();
        ProductQualities randomQuality = qualities[this.random.nextInt(qualities.length)];

        double weight = 0.5 + this.random.nextDouble(4.5);
        String type = "Товар";
        double cost = this.BASE_PRICE + this.random.nextInt(100);

        this.product = new Product(
                randomProduct.toString(),
                weight,
                type,
                randomQuality.toString(),
                cost
        );

        System.out.println("Выбран продукт: " + this.product.getName() +
                " | Качество: " + this.product.getQuality() +
                " | Цена: " + this.product.getCost() +
                " | Вес: " + this.product.getWeight());
    }

    private void buyProduct() {
        double price = this.BASE_PRICE + this.random.nextInt(100);
        int amount = 1 + this.random.nextInt(5);
        double totalCost = price * amount;

        if (this.money < totalCost) {
            System.out.println("Недостаточно денег на покупку.");
            return;
        }

        this.money -= totalCost;
        this.wagon.load(this.product, amount);
        this.currentCity = this.nextCity;
        System.out.println("Куплено " + amount + " ед. " + this.product.getName() + ". Текущий город: " + this.currentCity);
    }
}