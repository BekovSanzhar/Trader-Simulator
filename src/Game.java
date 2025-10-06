import Enums.Events;

import java.util.Random;

public class Game {
    private Event event;
    private Wagon wagon;
    private Random random;

    public Game() {
        this.event = new Event(Events.ORDINARYDAY);
        this.wagon = new Wagon(100, 0, 5);
        this.random = new Random();
    }

    public Events rollEvent() {
        Events[] events = Events.values();
        int index = random.nextInt(events.length);
        return events[index];
    }

    public void applyRandomEvent() {
        Events event = rollEvent();
        System.out.println("Событие дня: " + event);
        applyEvent(event);
    }

    public void applyEvent(Events event) {
        switch (event) {
            case ORDINARYDAY -> ordinaryDay();
            case RAIN -> rain();
            case SMOOTH_ROAD -> smoothRoad();
            case CART_BROKE -> breakCart();
            case RIVER -> river();
            case ROADSIDE_INN -> repair();
            case MET_LOCAL -> metLocal();
            case HIGHWAYMEN -> highwaymen();
            case PRODUCT_GONE -> productGone();
            default -> {
            }
        }
    }

    private void ordinaryDay() {
        System.out.println("Обычный день. Телега едет без происшествий. Скорость: " + this.wagon.speed);
    }

    private void rain() {
        if (!this.wagon.isBroken()) {
            this.wagon.speed = Math.max(this.wagon.speed - 2, 3);
            System.out.println("Начался дождь — дорога скользкая. Скорость снижена до " + this.wagon.speed);
        } else {
            System.out.println("Телега сломана, дождь никак не влияет.");
        }
    }

    private void smoothRoad() {
        if (!this.wagon.isBroken()) {
            this.wagon.speed += 2;
            System.out.println("Ровная дорога! Телега ускорилась до " + this.wagon.speed);
        } else {
            System.out.println("Телега сломана, не может ускориться.");
        }
    }

    private void breakCart() {
        if (!this.wagon.isBroken()) {
            this.wagon.broken = true;
            this.wagon.speed = 0;
            System.out.println("Телега сломалась! Скорость упала до 0.");
        } else {
            System.out.println("Телега уже сломана.");
        }
    }

    private void river() {
        if (!this.wagon.isBroken()) {
            this.wagon.speed = Math.max(this.wagon.speed - 3, 2);
            System.out.println("Переправа через реку замедлила движение. Скорость: " + this.wagon.speed);
        } else {
            System.out.println("Телега сломана, переправа невозможна.");
        }
    }

    private void highwaymen() {
        if (!this.wagon.isBroken()) {
            this.wagon.speed = Math.max(this.wagon.speed - 3, 4);
            System.out.println("Бандиты атаковали телегу, скорость снижена до " + this.wagon.speed);
        } else {
            System.out.println("Телега сломана!");
        }
    }

    private void metLocal() {
        if (!this.wagon.isBroken()) {
            this.wagon.speed += 2;
            System.out.println("Торговец встретил по дороге местного и узнал дорогу. Скорость " + this.wagon.speed);
        } else {
            System.out.println("Телега сломана!");
        }

    }

    private void repair() {
        if (!this.wagon.isBroken()) {
            this.wagon.broken = false;
            this.wagon.speed = 8;
            System.out.println("Телега отремонтирована на постоялом дворе! Скорость восстановлена до " + this.wagon.speed);
        } else {
            System.out.println("Телега в порядке, ремонт не требуется.");
        }
    }

    private void productGone() {
        if (!this.wagon.isBroken()) {
            System.out.println("Все товары испортились!");
        } else {
            System.out.println("Телега сломана!");
        }
    }
}
