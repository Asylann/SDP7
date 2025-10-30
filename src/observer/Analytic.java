package observer;

public class Analytic implements Observer{
    private String name;

    public Analytic(String name) {
        this.name = name;
    }

    @Override
    public void update(String crypto_coin, double price) {
        System.out.println(name + " Analytic noticed " + crypto_coin + " changed to $" + price);
    }

    @Override
    public void getMessage(String message) {
        System.out.println(name + " Analytic get the message about "+message);
    }
}
