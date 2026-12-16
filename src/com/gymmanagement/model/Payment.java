package com.gymmanagement.model;

public class Payment {
    private String paymentId;
    private String memberId;
    private double amount;
    private String paymentDate;
    private String paymentMethod;

    public Payment( String paymentId, String memberId,
                    double amount, String paymentDate,
                    String paymentMethod) {
        this.paymentId = paymentId;
        this.memberId = memberId;
        this.amount = amount;
        this.paymentDate = paymentDate;
        this.paymentMethod = paymentMethod;
    }
    public String getPaymentId(){
        return paymentId;
    }

    public String getMemberId() {
        return memberId;
    }

    public double getAmount() {
        return amount;
    }

    public String getPaymentDate() {
        return paymentDate;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }
    public void displayPaymentDetails(){
        System.out.println("\n====PAYMENT DETAILS====");
        System.out.println("Payment ID: " + paymentId);
        System.out.println("Member ID: " + memberId);
        System.out.println("Amount: $" + amount);
        System.out.println("Payment Date: " +  paymentDate);
        System.out.println("Payment Method: " + paymentMethod);
    }
}
