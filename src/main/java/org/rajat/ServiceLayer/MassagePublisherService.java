package org.rajat.ServiceLayer;

import org.rajat.DomainLayer.Message;

import java.util.UUID;

public class MassagePublisherService {

    private TopicService topicService;


    public String publishMessage(String id , String content){
        if(topicService.getTopicById(id)!=null){
            String messageId  = UUID.randomUUID().toString();
            Message message = new Message(messageId,id,content,System.currentTimeMillis());
            return messageId;
        }else{
            System.out.println("ID does Not Exists");
            return null;
        }
    }
}
