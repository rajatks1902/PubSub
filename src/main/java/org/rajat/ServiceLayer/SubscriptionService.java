package org.rajat.ServiceLayer;

import org.rajat.DomainLayer.Subscriber;
import org.rajat.DomainLayer.Subscription;
import org.rajat.DomainLayer.Topic;
import org.rajat.InvalidRequestException;
import org.rajat.RepoLayer.SubscriptionDao;

import java.util.UUID;

public class SubscriptionService {

    private  SubscriberService subscriberService;

    private TopicService topicService;

    private SubscriptionDao subscriptionDao;

    public Subscription subscribeToTopic(String email , String topicID) throws InvalidRequestException {
        Topic topic =topicService.getTopicById(topicID);
        if(topic==null){
            throw new InvalidRequestException("Topic Does not exits");
        }
        Subscriber subscriber =subscriberService.getSubscriber(email);
        if(subscriber==null){
            throw new InvalidRequestException("Subscriber Does not exits");
        }
        String subscriptionId = UUID.randomUUID().toString();
        Subscription subscription = new Subscription(subscriptionId,topic.getId(),subscriber.getId(),true,System.currentTimeMillis());
        subscriptionDao.addSubscription(subscription);
        return subscription;

    }

    public boolean unsubscribeFromTopic(String subscriptionId){
        subscriptionDao.removeSubscription(subscriptionId);
        return true;
    }
}
