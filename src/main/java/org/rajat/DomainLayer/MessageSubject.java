package org.rajat.DomainLayer;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class MessageSubject {
    private List<Notification> emailSubscribers;
    private List<Notification> realtimeSubscribers;

    public MessageSubject() {
        this.emailSubscribers = new CopyOnWriteArrayList<>();
        this.realtimeSubscribers = new CopyOnWriteArrayList<>();
    }

    public void addEmailSubscriber(Notification subscriber) {
        emailSubscribers.add(subscriber);
    }

    public void removeEmailSubscriber(Notification subscriber) {
        emailSubscribers.remove(subscriber);
    }

    public void addRealtimeSubscriber(Notification subscriber) {
        realtimeSubscribers.add(subscriber);
    }

    public void removeRealtimeSubscriber(Notification subscriber) {
        realtimeSubscribers.remove(subscriber);
    }

    public void notify(Message message) {
        notifyEmailSubscribers(message);
        notifyRealtimeSubscribers(message);
    }

    public void notifyEmailSubscribers(Message message) {
        for (Notification subscriber : emailSubscribers) {
            subscriber.notifyMessage(message);
        }
    }

    public void notifyRealtimeSubscribers(Message message) {
        for (Notification subscriber : realtimeSubscribers) {
            subscriber.notifyMessage(message);
        }
    }

    public List<Notification> getEmailSubscribers() {
        return new ArrayList<>(emailSubscribers);
    }

    public List<Notification> getRealtimeSubscribers() {
        return new ArrayList<>(realtimeSubscribers);
    }
}

