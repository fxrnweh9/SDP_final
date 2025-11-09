package observer;

import factory.Ticket;

public class UserObserver implements TicketObserver {

    String userName;

    public UserObserver(String userName) {
        this.userName = userName;
    }

    @Override
    public void update(String message) {
        System.out.println("[" + userName + " received] Status Update: " + message);
    }
}
