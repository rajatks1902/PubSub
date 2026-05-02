package org.rajat.DomainLayer;

public class Subscriber {

    private String id ;

    private String email ;

    private String realtimeConnectionId;

    private boolean isOnline;

    private Long lastHeartbeat;

    public Subscriber() {
    }

    public Subscriber(String id, String email, String realtimeConnectionId, boolean isOnline, Long lastHeartbeat) {
        this.id = id;
        this.email = email;
        this.realtimeConnectionId = realtimeConnectionId;
        this.isOnline = isOnline;
        this.lastHeartbeat = lastHeartbeat;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRealtimeConnectionId() {
        return realtimeConnectionId;
    }

    public void setRealtimeConnectionId(String realtimeConnectionId) {
        this.realtimeConnectionId = realtimeConnectionId;
    }

    public boolean isOnline() {
        return isOnline;
    }

    public void setOnline(boolean online) {
        isOnline = online;
    }

    public Long getLastHeartbeat() {
        return lastHeartbeat;
    }

    public void setLastHeartbeat(Long lastHeartbeat) {
        this.lastHeartbeat = lastHeartbeat;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Subscriber{");
        sb.append("id='").append(id).append('\'');
        sb.append(", email='").append(email).append('\'');
        sb.append(", realtimeConnectionId='").append(realtimeConnectionId).append('\'');
        sb.append(", isOnline=").append(isOnline);
        sb.append(", lastHeartbeat=").append(lastHeartbeat);
        sb.append('}');
        return sb.toString();
    }
}
