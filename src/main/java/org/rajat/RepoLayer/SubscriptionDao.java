package org.rajat.RepoLayer;

import org.rajat.DomainLayer.Subscription;

import java.util.*;

public class SubscriptionDao {

    HashMap<String , Subscription> subscriptionHashMap = new HashMap<>();

    HashMap<String, Set<String>> topicSubscription = new HashMap<>();


    public void addSubscription(Subscription subscription){
        subscriptionHashMap.put(subscription.getId(),subscription);
        topicSubscription
                .computeIfAbsent(subscription.getTopicId(), k -> new HashSet<>())
                .add(subscription.getSubscriberId());
    }

    public void removeSubscription(String  id){
        Subscription subscription = subscriptionHashMap.get(id);
        subscriptionHashMap.remove(id);

        topicSubscription.get(subscription.getTopicId()).remove(id);
    }


}
