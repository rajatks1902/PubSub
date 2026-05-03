package org.rajat.RepoLayer;

import org.rajat.DomainLayer.Subscriber;

import java.util.HashMap;
import java.util.Optional;

public class SubscriberDao {

    HashMap<String, Subscriber> subscriberInfo = new HashMap<>();

    public void createSubscriber(Subscriber subscriber){
        subscriberInfo.put(subscriber.getEmail(),subscriber);
    }

    public void updateSubscriber(Subscriber subscriber){
        subscriberInfo.put(subscriber.getEmail(),subscriber);
    }

    public Optional<Subscriber> getSubscriber(String email){
        return Optional.ofNullable(subscriberInfo.get(email));
    }
}
