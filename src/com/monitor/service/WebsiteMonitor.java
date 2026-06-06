package src.com.monitor.service;

import src.com.monitor.domain.Subscriptions;
import src.com.monitor.domain.Website;

import java.io.InputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class WebsiteMonitor {
    // A simple ArrayList tracking all registered active user subscriptions
    private final List<Subscriptions> registry = new ArrayList<Subscriptions>();
    private final Notification notificationService;

    public WebsiteMonitor(Notification notificationService) {
        this.notificationService = notificationService;
    }

    // CRUD/Management Operations
    public void register(Subscriptions sub) {
        registry.add(sub);
    }

    public void cancel(Subscriptions sub) {
        registry.remove(sub);
    }

    /**
     * Loops sequentially over the list to fetch data, match changes, and fire
     * alerts.
     */
    public void checkAllWebsites() {
        for (Subscriptions sub : registry) {
            try {
                // 1. Download the web page's raw text content
                String currentContent = downloadWebsite(sub.getWebsite().getUrl());
                Website website = sub.getWebsite();

                // 2. Evaluate if it's a completely new link or if changes exist
                if (website.getLastContentHash().isEmpty()) {
                    // Initial check: record the baseline content text
                    website.setLastContentHash(currentContent);
                    website.setLastChecked(System.currentTimeMillis());
                    System.out.println("-> Baseline recorded for: " + website.getUrl());
                } else if (!website.getLastContentHash().equals(currentContent)) {
                    // Update caught! Save the new content text and notify the user
                    website.setLastContentHash(currentContent);
                    website.setLastChecked(System.currentTimeMillis());

                    notificationService.send(sub, "Website change detected at: " + website.getUrl());
                } else {
                    System.out.println("-> Checked " + website.getUrl() + " (No changes found).");
                }
            } catch (Exception e) {
                System.err.println("Could not check website " + sub.getWebsite().getUrl() + ": " + e.getMessage());
            }
        }
    }

    /**
     * Uses a simple network Stream reader to convert web HTML text into a readable
     * String.
     */
    private String downloadWebsite(String urlAddress) throws Exception {
        URL url = new URL(urlAddress);
        InputStream in = url.openStream();
        Scanner scanner = new Scanner(in, "UTF-8");

        // Read the entire text stream in one motion
        scanner.useDelimiter("\\A");
        String content = scanner.hasNext() ? scanner.next() : "";

        scanner.close();
        in.close();
        return content;
    }
}