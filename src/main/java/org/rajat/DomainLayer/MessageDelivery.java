package org.rajat.DomainLayer;

import java.security.PrivateKey;

public class MessageDelivery {

    private String id ;

    private String messageId;

    private String subscriberId;

    private DeliveryChannel channel;

    private  Long createdAt;

    private  Long ackAt;
}
