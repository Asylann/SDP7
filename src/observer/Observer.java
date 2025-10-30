package observer;

public interface Observer {
    void update(String crypto_coin, double price);
    void getMessage(String message);
}
