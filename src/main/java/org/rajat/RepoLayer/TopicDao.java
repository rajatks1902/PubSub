package org.rajat.RepoLayer;

import org.rajat.DomainLayer.Topic;

import java.util.HashMap;
import java.util.List;
import java.util.Optional;

public class TopicDao {

    public static HashMap<String,Topic> topicHashMap = new HashMap<>();

    public static HashMap<String,Topic> topicHashMapById = new HashMap<>();

    public Optional<Topic> getTopicByName(String name){

        return Optional.of(topicHashMap.get(name));

    }

    public void addTopic(Topic topic){
        topicHashMapById.put(topic.getId(),topic);
        topicHashMap.put(topic.getName(),topic);
    }

    public void updateTopic(Topic topic){
        topicHashMapById.put(topic.getId(),topic);
        topicHashMap.put(topic.getName(),topic);
    }

    public void deleteTopic(String topicId){
        Topic topic = topicHashMapById.get(topicId);
        topicHashMapById.remove(topicId);
        topicHashMap.remove(topic.getName());
    }

    public Optional<Topic> getTopicById(String topicId){
        return Optional.of(topicHashMap.get(topicId));
    }

    public List<Topic> getAllTopics(){
        return (List<Topic>) topicHashMap.values();
    }
}
