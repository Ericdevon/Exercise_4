package src.com.monitor;

import src.com.monitor.domain.*;
import src.com.monitor.service.*;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        // 1. Initialize our service modules
        Notification notificationService = new Notification();
        WebsiteMonitor monitor = new WebsiteMonitor(notificationService);

        System.out.println("=== Website Monitor Project Startup ===");

        // 2. Set up a Mock User
        User nwUser = new User("Alice Smith", "alice@school.edu", "+15550144");

        // 3. Define target websites to track (using simple public pages for testing)
        Website exampleSite = new Website("https://example.com");
        Website textSite = new Website("http://textfiles.com/");

        // 4. Create preferences as Subscription instances
        Subscriptions sub1 = new Subscriptions(nwUser, exampleSite, Subscriptions.Frequency.MINUTELY,
                Subscriptions.Channel.EMAIL);
        Subscriptions sub2 = new Subscriptions(nwUser, textSite, Subscriptions.Frequency.HOURLY,
                Subscriptions.Channel.SMS);

        // 5. Register subscriptions inside the monitor system
        monitor.register(sub1);
        monitor.register(sub2);

        // 6. Simulate a manual run-through cycle
        System.out.println("\n--- Executing Run Cycle 1 (Establishes Baselines) ---");
        monitor.checkAllWebsites();

        System.out.println("\n--- Executing Run Cycle 2 (Checks for updates) ---");
        // Running it again right away will show "No changes found" unless the web pages
        // update in that split second
        monitor.checkAllWebsites();

        // 7. Show how a user cancels a subscription
        System.out.println("\nCanceling subscription for textfiles.com...");
        monitor.cancel(sub2);

        System.out.println("=== System execution finished ===");
    }
}