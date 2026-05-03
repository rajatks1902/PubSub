package org.rajat.ControllerLayer;

import org.rajat.DomainLayer.Subscription;
import org.rajat.InvalidRequestException;
import org.rajat.ServiceLayer.SubscriptionService;

public class SubscriptionController {

    private SubscriptionService subscriptionService;

    public Subscription subscribeToTopic(String topicId , String emailId) throws InvalidRequestException {
        return  subscriptionService.subscribeToTopic(emailId,topicId);
    }

    public boolean unsubscribeFromTopic(String subscriberId){
                return subscriptionService.unsubscribeFromTopic(subscriberId);

    }
}
