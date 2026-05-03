package org.rajat.ControllerLayer;

import org.rajat.DomainLayer.Subscriber;
import org.rajat.InvalidRequestException;
import org.rajat.RepoLayer.SubscriberDao;
import org.rajat.ServiceLayer.SubscriberService;

import java.util.Optional;
import java.util.UUID;

public class SubscriberController {

   private SubscriberService subscriberService;


    public String  registerSubscriber(String email) throws InvalidRequestException {
        return subscriberService.registerSubscriber(email);
    }

    public boolean goOnline(String id) throws InvalidRequestException {
        return subscriberService.goOnline(id);
    }

    public boolean goOffline(String id) throws InvalidRequestException {
        return subscriberService.goOffline(id);
    }

}
