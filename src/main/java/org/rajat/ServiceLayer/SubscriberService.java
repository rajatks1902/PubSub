package org.rajat.ServiceLayer;

import org.rajat.DomainLayer.Subscriber;
import org.rajat.InvalidRequestException;
import org.rajat.RepoLayer.SubscriberDao;

import java.util.Optional;
import java.util.UUID;

public class SubscriberService {

    private SubscriberDao subscriberDao;

    public String  registerSubscriber(String email) throws InvalidRequestException {
        if(subscriberDao.getSubscriber(email).isPresent()){
            throw  new InvalidRequestException("Subscriber with Provided Email Already Exists");
        }else{
            String subscriberId = UUID.randomUUID().toString();
            Subscriber subscriber = new Subscriber(subscriberId,email,null,true,null);
            subscriberDao.createSubscriber(subscriber);
            return subscriberId;
        }
    }

    public boolean goOnline(String id) throws InvalidRequestException {
        Optional<Subscriber> subscriber=subscriberDao.getSubscriber(id);
        if(subscriber.isPresent()){
            if(!subscriber.get().isOnline()) {
                subscriber.get().setOnline(true);
                subscriberDao.updateSubscriber(subscriber.get());
            }
            return true;
        }else{
            throw new InvalidRequestException("Subscriber Does not exists");
        }
    }

    public boolean goOffline(String id) throws InvalidRequestException {
        Optional<Subscriber> subscriber=subscriberDao.getSubscriber(id);
        if(subscriber.isPresent()){
            if(subscriber.get().isOnline()) {
                subscriber.get().setOnline(false);
                subscriberDao.updateSubscriber(subscriber.get());
            }
            return true;
        }else{
            throw new InvalidRequestException("Subscriber Does not exists");
        }
    }

    public Subscriber getSubscriber(String email){
        Optional<Subscriber> subscriber = subscriberDao.getSubscriber(email);
        return  subscriber.orElse(null);
    }
}
