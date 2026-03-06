package com.tiktokflame.model;

public class StreakResult {
    private boolean canContinue;
    private boolean shouldIncrement;
    private int daysGap;

    public StreakResult(boolean canContinue, boolean shouldIncrement, int daysGap) {
        this.canContinue = canContinue;
        this.shouldIncrement = shouldIncrement;
        this.daysGap = daysGap;
    }

    public boolean isCanContinue() {
        return canContinue;
    }

    public boolean isShouldIncrement() {
        return shouldIncrement;
    }

    public int getDaysGap() {
        return daysGap;
    }

    @Override
    public String toString() {
        return "StreakResult{" +
                "canContinue=" + canContinue +
                ", shouldIncrement=" + shouldIncrement +
                ", daysGap=" + daysGap +
                '}';
    }
}