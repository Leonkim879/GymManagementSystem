
package com.gymmanagement.model;

public class MonthlyPlan extends MembershipPlan {

    public MonthlyPlan() {
        super("Monthly", 30.0, 1);
    }

    @Override
    public double calculatePrice() {
        return getPrice();
    }
}

