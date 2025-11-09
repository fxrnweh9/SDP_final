package observer;

import java.util.ArrayList;
import java.util.List;

public class TicketSubject {

    private List<TicketObserver> observers = new ArrayList<>();

    public void attach(TicketObserver observer) {
        observers.add(observer);
        System.out.println("User " + ((UserObserver)observer).userName + " is now subscribed.");
    }

    public void detach(TicketObserver observer) {
        observers.remove(observer);
        System.out.println("User " + ((UserObserver)observer).userName + " is unsubscribed.");
    }

    public void notifyObservers(String message) {
        for (TicketObserver observer : observers) {
            observer.update(message);
        }
    }
}
