import Enums.Cities;

public class Main {
    public static void main(String[] args) {
        Game game = new Game();
        game.applyRandomEvent();
        Trader trader = new Trader(Cities.ALMATY, 5000);
        trader.startTrading();
    }
}
