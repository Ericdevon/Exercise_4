package src.com.monitor.domain;

public class Website {
    private String url;
    private String lastContentHash; // In this version, this just stores the raw HTML string text
    private long lastChecked;

    public Website(String url) {
        this.url = url;
        this.lastContentHash = ""; // Starts empty
        this.lastChecked = 0;
    }

    // Getters and Setters
    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getLastContentHash() {
        return lastContentHash;
    }

    public void setLastContentHash(String lastContentHash) {
        this.lastContentHash = lastContentHash;
    }

    public long getLastChecked() {
        return lastChecked;
    }

    public void setLastChecked(long lastChecked) {
        this.lastChecked = lastChecked;
    }
}