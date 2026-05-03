package org.rajat.ServiceLayer;

import org.rajat.DomainLayer.Message;
import org.rajat.DomainLayer.Topic;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

public class MassagePublisherService {

    private TopicService topicService;


    public String publishMessage(String id , String content){
        if(topicService.getTopicById(id)!=null){
            String messageId  = UUID.randomUUID().toString();
            Message message = new Message(messageId,id,content,System.currentTimeMillis());
            CompletableFuture.runAsync(()-> processMessageDeliveryAsync(message, topicService.getTopicById(id)));
            return messageId;
        }else{
            System.out.println("ID does Not Exists");
            return null;
        }

    }


    private void processMessageDeliveryAsync(Message message, Topic topic) {
        topic.getMessageSubject().notify(message);
        System.out.println("Background processing completed for message: " + message.getId());
    }
}