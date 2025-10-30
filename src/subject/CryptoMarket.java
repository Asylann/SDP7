package subject;

import observer.Observer;

import java.util.ArrayList;
public class CryptoMarket implements Subject {
    private ArrayList<Observer> observers = new ArrayList<>();
    private String crypto_coin;
    private double price;

    public CryptoMarket(String crypto_coin, double price) {
        this.crypto_coin = crypto_coin;
        this.price = price;
    }

    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    public void setPrice(double newPrice) {
        this.price = newPrice;
        notifyObservers();
    }

    public void sendMessageToObservers(String message) {
        for (int i = 0;i<observers.size();i++) {
            observers.get(i).getMessage(message);
        }
    }

    public void notifyObservers() {
        if (observers.isEmpty()) {
            System.out.println("No one noticed");
        }
        for (int i = 0;i<observers.size();i++) {
            observers.get(i).update(crypto_coin, price);
        }
    }
}