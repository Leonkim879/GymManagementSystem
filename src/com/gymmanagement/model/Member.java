
package com.gymmanagement.model;

public class Member extends Person {

    // Member-specific attributes
    private String memberId;
    private String membershipPlan;

    // Constructor
    public Member(String name, int age, String phone,
                  String email, String memberId,
                  String membershipPlan) {

        super(name, age, phone, email);

        this.memberId = memberId;
        this.membershipPlan = membershipPlan;
    }

    // Getter methods
    public String getMemberId() {
        return memberId;
    }

    public String getMembershipPlan() {
        return membershipPlan;
    }

    // Setter methods
    public void setMembershipPlan(String membershipPlan) {
        this.membershipPlan = membershipPlan;
    }

    // Display member information
    @Override
    public void displayDetails() {

        System.out.println("\n===== MEMBER DETAILS =====");

        super.displayDetails();

        System.out.println("Member ID: " + memberId);
        System.out.println("Membership Plan: " + membershipPlan);
    }
}

