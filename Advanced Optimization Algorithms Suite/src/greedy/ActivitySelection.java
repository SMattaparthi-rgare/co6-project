package greedy;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

import model.Activity;

public class ActivitySelection {

    public static void run() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of activities: ");
        int n = sc.nextInt();

        Activity[] activities = new Activity[n];

        System.out.println("Enter start time and finish time for each activity:");

        for (int i = 0; i < n; i++) {
            int start = sc.nextInt();
            int finish = sc.nextInt();
            activities[i] = new Activity(i, start, finish);
        }

        // Step 1: Sort by finish time (Greedy choice)
        Arrays.sort(activities, Comparator.comparingInt(a -> a.finish));

        System.out.println("\nSelected Activities:");

        // Step 2: Pick first activity
        int count = 0;
        int lastFinishTime = -1;

        for (Activity act : activities) {

            if (act.start >= lastFinishTime) {
                System.out.println("Activity " + act.id +
                        " (Start: " + act.start +
                        ", Finish: " + act.finish + ")");
                lastFinishTime = act.finish;
                count++;
            }
        }

        System.out.println("\nTotal Selected Activities: " + count);
    }
}