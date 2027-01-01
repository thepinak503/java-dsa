package com.dsa.stage14.greedy;

public class GasStation {

    public int canCompleteCircuit(int[] gas, int[] cost) {
        validate(gas, cost);
        long totalBalance = 0L;
        long currentBalance = 0L;
        int start = 0;
        for (int i = 0; i < gas.length; i++) {
            long delta = (long) gas[i] - cost[i];
            totalBalance += delta;
            currentBalance += delta;
            if (currentBalance < 0) {
                start = i + 1;
                currentBalance = 0;
            }
        }
        return totalBalance < 0 ? -1 : start;
    }

    public int canCompleteCircuitBrute(int[] gas, int[] cost) {
        validate(gas, cost);
        int n = gas.length;
        for (int start = 0; start < n; start++) {
            long tank = 0L;
            boolean completed = true;
            for (int step = 0; step < n; step++) {
                int station = (start + step) % n;
                tank += (long) gas[station] - cost[station];
                if (tank < 0) {
                    completed = false;
                    break;
                }
            }
            if (completed) {
                return start;
            }
        }
        return -1;
    }

    private void validate(int[] gas, int[] cost) {
        if (gas == null || cost == null) {
            throw new IllegalArgumentException("Gas and cost arrays must not be null");
        }
        if (gas.length != cost.length) {
            throw new IllegalArgumentException("Gas and cost arrays must have the same length");
        }
        if (gas.length == 0) {
            throw new IllegalArgumentException("At least one station is required");
        }
        for (int i = 0; i < gas.length; i++) {
            if (gas[i] < 0) {
                throw new IllegalArgumentException("Gas amounts must not be negative");
            }
            if (cost[i] < 0) {
                throw new IllegalArgumentException("Costs must not be negative");
            }
        }
    }
}
