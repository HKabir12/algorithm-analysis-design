package activity;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Activity> activityList = new ArrayList<>();
        activityList.add(new Activity(1, 3));
        activityList.add(new Activity(2, 4));
        activityList.add(new Activity(3, 5));
        activityList.add(new Activity(0, 6));
        activityList.add(new Activity(5, 7));
        activityList.add(new Activity(8, 9));
        activityList.add(new Activity(5, 9));

        ActivitySelector selector = new ActivitySelector(activityList);
        selector.selectActivities();
    }
}
