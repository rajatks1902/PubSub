package org.rajat.ControllerLayer;

import org.rajat.ServiceLayer.TopicService;

public class TopicController {

    private TopicService topicService;

    public TopicController(TopicService topicService){
        this.topicService=topicService;
    }

    public String createTopic(String topicId , String name , String message){

        return topicService.topicCreationFlow(topicId,name,message);

    }
}
