package com.oops.entity;

public class SavingsAccount extends Account{ // s1 s2
    private static double rateOfInterest;
    private static double dailyLimit;
    private double balance;

    public static double getRateOfInterest() {
        return rateOfInterest;
    }

    public static void setRateOfInterest(double rateOfInterest) {
        SavingsAccount.rateOfInterest = rateOfInterest;
    }

    public static double getDailyLimit() {
        return dailyLimit;
    }

    public static void setDailyLimit(double dalyLimit) {
        SavingsAccount.dailyLimit = dalyLimit;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return "SavingsAccount{" +
                "id=" + getId() +
                " date of creation=" + getDateOfCreation() +
                " balance=" + balance +
                " rate of interest=" + rateOfInterest +
                " daily limit=" + dailyLimit +
                '}';
    }
}