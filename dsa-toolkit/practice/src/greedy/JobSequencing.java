package greedy;

import java.util.Arrays;

public class JobSequencing {

    static class Job {
        char id;
        int deadline;
        int profit;

        Job(char id, int deadline, int profit) {
            this.id = id;
            this.deadline = deadline;
            this.profit = profit;
        }
    }

    public static int[] jobSequencing(Job[] jobs) {
        Arrays.sort(jobs, (a, b) -> b.profit - a.profit);

        int maxDeadline = 0;
        for (Job job : jobs) maxDeadline = Math.max(maxDeadline, job.deadline);

        char[] result = new char[maxDeadline + 1];
        Arrays.fill(result, '_');
        boolean[] slot = new boolean[maxDeadline + 1];

        int totalProfit = 0;
        int jobCount = 0;

        for (Job job : jobs) {
            for (int j = Math.min(maxDeadline, job.deadline); j >= 1; j--) {
                if (!slot[j]) {
                    slot[j] = true;
                    result[j] = job.id;
                    totalProfit += job.profit;
                    jobCount++;
                    break;
                }
            }
        }

        System.out.print("Scheduled jobs: ");
        for (int i = 1; i <= maxDeadline; i++) {
            if (result[i] != '_') System.out.print(result[i] + " ");
        }
        System.out.println();

        return new int[]{jobCount, totalProfit};
    }

    public static void main(String[] args) {
        // Test 1: Classic example
        Job[] jobs1 = {
            new Job('a', 4, 20),
            new Job('b', 1, 10),
            new Job('c', 1, 40),
            new Job('d', 1, 30)
        };
        int[] res1 = jobSequencing(jobs1);
        System.out.println("Test 1: jobs=" + res1[0] + " profit=" + res1[1] + " (expected 2 60)");

        // Test 2: Larger example
        Job[] jobs2 = {
            new Job('a', 2, 100),
            new Job('b', 1, 19),
            new Job('c', 2, 27),
            new Job('d', 1, 25),
            new Job('e', 3, 15)
        };
        int[] res2 = jobSequencing(jobs2);
        System.out.println("Test 2: jobs=" + res2[0] + " profit=" + res2[1] + " (expected 3 142)");

        // Test 3: All same deadline
        Job[] jobs3 = {
            new Job('a', 1, 50),
            new Job('b', 1, 10),
            new Job('c', 1, 30)
        };
        int[] res3 = jobSequencing(jobs3);
        System.out.println("Test 3: jobs=" + res3[0] + " profit=" + res3[1] + " (expected 1 50)");
    }
}
