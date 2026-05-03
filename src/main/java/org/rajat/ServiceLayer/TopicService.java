package org.rajat.ServiceLayer;

import org.rajat.DomainLayer.Topic;
import org.rajat.RepoLayer.TopicDao;

import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class TopicService {

    private TopicDao topicDao;

    public String topicCreationFlow(String topicName ) throws IOException {
        Long topicCreationTime  = System.currentTimeMillis();
        Optional<Topic> entity = topicDao.getTopicByName(topicName);
        if(entity.isPresent()){
            throw new IOException("Topic Already Exists");
        }
        String topicId = UUID.randomUUID().toString();
        Topic topic = new Topic(topicId, topicName, true,topicCreationTime);
        topicDao.addTopic(topic);

        return topicId;
    }

    public List<Topic> getAllTopics(){
        return  topicDao.getAllTopics();
    }

    public boolean deactivateTopic(String id) {

        Optional<Topic> topic =topicDao.getTopicById(id);
        if(topic.isPresent()){
            topic.get().setActive(false);
            topicDao.updateTopic(topic.get());
            return true;
        }else{
            System.out.println("Topic Does Not Exist Update Ignored");
            return false;
        }
    }

    public Topic getTopicById(String id){
        Optional<Topic> topic =topicDao.getTopicById(id);
        return topic.orElse(null);
    }
}
