import observer.Analytic;
import observer.Trader;
import subject.CryptoMarket;

public class Main {
    public static void main(String[] args) {
        CryptoMarket bitcoin = new CryptoMarket("BitCoin", 64000);

        Trader alice = new Trader("Alice");
        Trader bob = new Trader("Bob");
        Analytic mike = new Analytic("Mike");

        bitcoin.addObserver(alice);
        bitcoin.addObserver(bob);
        bitcoin.addObserver(mike);

        bitcoin.setPrice(65800);
        bitcoin.setPrice(45.678);
        bitcoin.sendMessageToObservers("Thank you all for supporting our crypto Coin");
        bitcoin.removeObserver(bob);
        bitcoin.setPrice(80000);
        bitcoin.sendMessageToObservers("Mentioning about we are 10 years in the CryptoMarket!!!");
        bitcoin.removeObserver(alice);
        bitcoin.setPrice(9999999);
    }
}