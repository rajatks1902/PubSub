package org.rajat.DomainLayer;

public class Subscription {

    private  String id ;

    private String topicId;

    private String SubscriberId ;

    private boolean isActive;

    private Long createdAt;

    public Subscription(String id, String topicId, String subscriberId, boolean isActive, Long createdAt) {
        this.id = id;
        this.topicId = topicId;
        SubscriberId = subscriberId;
        this.isActive = isActive;
        this.createdAt = createdAt;
    }

    public Subscription() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTopicId() {
        return topicId;
    }

    public void setTopicId(String topicId) {
        this.topicId = topicId;
    }

    public String getSubscriberId() {
        return SubscriberId;
    }

    public void setSubscriberId(String subscriberId) {
        SubscriberId = subscriberId;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public Long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Long createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Subscription{");
        sb.append("id='").append(id).append('\'');
        sb.append(", topicId='").append(topicId).append('\'');
        sb.append(", SubscriberId='").append(SubscriberId).append('\'');
        sb.append(", isActive=").append(isActive);
        sb.append(", createdAt=").append(createdAt);
        sb.append('}');
        return sb.toString();
    }
}
