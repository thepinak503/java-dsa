package com.dsa.stage14.greedy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class JobSequencing {

    public record Job(String name, int deadline, int profit) {
        public Job {
            if (name == null || name.isBlank()) {
                throw new IllegalArgumentException("Job name must not be blank");
            }
            if (deadline < 1) {
                throw new IllegalArgumentException("Job deadline must be at least 1");
            }
            if (profit < 0) {
                throw new IllegalArgumentException("Job profit must not be negative");
            }
        }
    }

    public record Schedule(List<String> jobNames, int totalProfit) {
        public Schedule {
            if (jobNames == null) {
                throw new IllegalArgumentException("Job names must not be null");
            }
            jobNames = List.copyOf(jobNames);
        }
    }

    public Schedule schedule(Job[] jobs) {
        if (jobs == null) {
            throw new IllegalArgumentException("Jobs must not be null");
        }
        if (jobs.length == 0) {
            return new Schedule(List.of(), 0);
        }
        for (Job job : jobs) {
            if (job == null) {
                throw new IllegalArgumentException("Jobs must not contain null entries");
            }
        }
        Job[] sorted = jobs.clone();
        Arrays.sort(sorted, (a, b) -> Integer.compare(b.profit(), a.profit()));
        int slotLimit = sorted.length;
        boolean[] occupied = new boolean[slotLimit + 1];
        String[] assigned = new String[slotLimit + 1];
        int totalProfit = 0;
        for (Job job : sorted) {
            int latestSlot = Math.min(job.deadline(), slotLimit);
            while (latestSlot >= 1 && occupied[latestSlot]) {
                latestSlot--;
            }
            if (latestSlot >= 1) {
                occupied[latestSlot] = true;
                assigned[latestSlot] = job.name();
                totalProfit += job.profit();
            }
        }
        List<String> names = new ArrayList<>();
        for (int slot = 1; slot <= slotLimit; slot++) {
            if (occupied[slot]) {
                names.add(assigned[slot]);
            }
        }
        return new Schedule(names, totalProfit);
    }

    public int maxProfit(Job[] jobs) {
        return schedule(jobs).totalProfit();
    }
}
