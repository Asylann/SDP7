package subject;

import observer.Observer;

public interface Subject {
    void notifyObservers();
    void sendMessageToObservers(String message);
    void setPrice(double newPrice);
    void removeObserver(Observer investor);
    void addObserver(Observer investor);
}
