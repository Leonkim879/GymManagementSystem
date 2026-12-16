
package com.gymmanagement.model;

public class YearlyPlan extends MembershipPlan {

    public YearlyPlan() {
        super("Yearly", 300.0, 12);
    }

    @Override
    public double calculatePrice() {
        return getPrice();
    }
}

