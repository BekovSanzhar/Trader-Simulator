import Enums.Events;


public class Wagon {
    public final int capacity;
    public int currentWeight;
    public int speed;
    public boolean broken;

    public Wagon(int capacity, int weight, int speed) {
        this.capacity = capacity;
        this.currentWeight = weight;
        this.speed = speed;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getCurrentWeight() {
        return currentWeight;
    }

    public int getSpeed() {
        return speed;
    }

    public boolean isBroken() {
        return broken;
    }

    public void load(Product product, int amount) {
        int totalWeight = (int) (product.getWeight() * amount);
        if (currentWeight + totalWeight <= capacity) {
            currentWeight += totalWeight;
            System.out.println("В телегу загружено " + amount + " шт. (" + totalWeight + " кг). Текущая загрузка: " + currentWeight + "/" + capacity);
        } else {
            System.out.println("Недостаточно места в телеге! Нужно: " + totalWeight + ", свободно: " + (capacity - currentWeight));
        }
    }
}

