package com.gymmanagement.service;

import com.gymmanagement.model.Payment;

import java.util.ArrayList;

public class PaymentService {
    private ArrayList<Payment> payments = new ArrayList<>();
    public void recordPayment(Payment payment) {
        payments.add(payment);
        System.out.println("Payment recorded successfully.");
    }
    public void viewAllPayments() {

        if (payments.isEmpty()) {
            System.out.println("No payments recorded yet.");
            return;
        }

        for (Payment payment : payments) {
            payment.displayPaymentDetails();
            System.out.println("----------------------");
        }
    }
    public int getTotalPayments() {
        return payments.size();
    }
    public double getTotalRevenue() {
        double total = 0;
        for (Payment payment: payments){
            total +=payment.getAmount();
        }
        return total;
    }
}



