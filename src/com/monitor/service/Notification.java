package src.com.monitor.service;

import src.com.monitor.domain.Subscriptions;

public class Notification {

    /**
     * Prints an alert simulation based on the user's preferred communication
     * channel.
     */
    public void send(Subscriptions sub, String message) {
        switch (sub.getChannel()) {
            case EMAIL:
                System.out.printf("[EMAIL -> Sent to %s]: %s%n", sub.getUser().getEmail(), message);
                break;

            case SMS:
                System.out.printf("[SMS -> Sent to %s]: %s%n", sub.getUser().getPhoneNumber(), message);
                break;
        }
    }
}