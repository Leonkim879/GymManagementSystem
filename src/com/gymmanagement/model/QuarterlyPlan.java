
package com.gymmanagement.model;

public class QuarterlyPlan extends MembershipPlan {

    public QuarterlyPlan() {
        super("Quarterly", 80.0, 3);
    }

    @Override
    public double calculatePrice() {
        return getPrice();
    }
}

