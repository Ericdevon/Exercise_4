package src.com.monitor.domain;

import java.util.UUID;

public class Subscriptions {
    // Simple enums for preferences
    public enum Frequency {
        MINUTELY, HOURLY, DAILY
    }

    public enum Channel {
        EMAIL, SMS
    }

    private UUID id;
    private User user;
    private Website website;
    private Frequency frequency;
    private Channel channel;

    public Subscriptions(User user, Website website, Frequency frequency, Channel channel) {
        this.id = UUID.randomUUID();
        this.user = user;
        this.website = website;
        this.frequency = frequency;
        this.channel = channel;
    }

    // Getters and Setters
    public UUID getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Website getWebsite() {
        return website;
    }

    public void setWebsite(Website website) {
        this.website = website;
    }

    public Frequency getFrequency() {
        return frequency;
    }

    public void setFrequency(Frequency frequency) {
        this.frequency = frequency;
    }

    public Channel getChannel() {
        return channel;
    }

    public void setChannel(Channel channel) {
        this.channel = channel;
    }
}