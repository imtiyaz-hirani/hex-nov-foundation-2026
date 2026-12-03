package com.oops.entity;

public class CurrentAccount extends Account{
    private static double rateOfInterest;
    private String gstNumber;
    private double balance;

    public String getGstNumber() {
        return gstNumber;
    }

    public void setGstNumber(String gstNumber) {
        this.gstNumber = gstNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public static double getRateOfInterest() {
        return rateOfInterest;
    }

    public static void setRateOfInterest(double rateOfInterest) {
        CurrentAccount.rateOfInterest = rateOfInterest;
    }

    @Override
    public String toString() {
        return "CurrentAccount{" +
                "id=" + getId() +
                " date of creation=" + getDateOfCreation() +
                " gstNumber='" + gstNumber + '\'' +
                " rate of interest=" + rateOfInterest +
                " balance=" + balance +
                '}';
    }
}
