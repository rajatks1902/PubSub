package org.rajat.ServiceLayer;

import org.rajat.DomainLayer.Message;
import org.rajat.DomainLayer.Topic;

import java.util.UUID;

public class TopicService {


    public String topicCreationFlow(String id , String topicName , String message){
        Long topicCreationTime  = System.currentTimeMillis();
        Topic topic = new Topic(id, topicName, true,topicCreationTime );

        String messageId = UUID.randomUUID().toString();
        Message message1 = new Message(messageId, id, message, topicCreationTime);

        return messageId;
    }
}
