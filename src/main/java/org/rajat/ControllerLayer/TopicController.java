package org.rajat.ControllerLayer;

import org.rajat.DomainLayer.Topic;
import org.rajat.ServiceLayer.TopicService;

import java.io.IOException;
import java.util.List;

public class TopicController {

    private final TopicService topicService;

    public TopicController(TopicService topicService){
        this.topicService=topicService;
    }

    public String createTopic( String name ) throws IOException {

        return topicService.topicCreationFlow(name);

    }

    public List<Topic> getAllTopic(){
        return topicService.getAllTopics();
    }

    public boolean deactivateTopic(String id){
        return topicService.deactivateTopic(id);
    }
}
