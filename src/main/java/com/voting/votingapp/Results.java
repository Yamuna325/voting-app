package com.voting.votingapp;

public class Results {

    private int optionA;
    private int optionB;
    private int optionC;

    public void vote(String option) {
        if ("Option A".equals(option)) {
            optionA++;
        } else if ("Option B".equals(option)) {
            optionB++;
        } else if ("Option C".equals(option)) {
            optionC++;
        }
    }

    public int getOptionA() {
        return optionA;
    }

    public int getOptionB() {
        return optionB;
    }

    public int getOptionC() {
        return optionC;
    }
}