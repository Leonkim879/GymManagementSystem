package com.gymmanagement.model;

public abstract class MembershipPlan {

    private String planName;
    private double price;
    private int durationInMonths;

    public MembershipPlan(String planName, double price,
                          int durationInMonths) {
        this.planName = planName;
        this.price = price;
        this.durationInMonths = durationInMonths;
    }

    public String getPlanName() {
        return planName;
    }

    public double getPrice() {
        return price;
    }

    public int getDurationInMonths() {
        return durationInMonths;
    }

    public abstract double calculatePrice();

    public void displayPlanDetails() {
        System.out.println("Plan: " + planName);
        System.out.println("Price: €" + calculatePrice());
        System.out.println("Duration: " + durationInMonths + " months");
    }
}

