package activity;

import java.util.*;

public class ActivitySelector {
    private List<Activity> activities;

    public ActivitySelector(List<Activity> activities) {
        this.activities = activities;
    }

    public void selectActivities() {
        Collections.sort(activities);
        int count = 1;
        System.out.println("Selected Activities:");
        System.out.println("(" + activities.get(0).start + ", " + activities.get(0).end + ")");
        int lastEnd = activities.get(0).end;

        for (int i = 1; i < activities.size(); i++) {
            if (activities.get(i).start >= lastEnd) {
                System.out.println("(" + activities.get(i).start + ", " + activities.get(i).end + ")");
                lastEnd = activities.get(i).end;
                count++;
            }
        }

        System.out.println("Total selected: " + count);
    }
}
