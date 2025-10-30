package observer;

public class Trader implements Observer {
    private String name;

    public Trader(String name) {
        this.name = name;
    }

    @Override
    public void update(String crypto_coin, double price) {
        System.out.println(name + " Trader noticed " + crypto_coin + " changed to $" + price);
    }

    @Override
    public void getMessage(String message) {
        System.out.println(name + " Trader get the message about "+message);
    }


}
