
package com.gymmanagement.model;

public class Trainer extends Person {

    // Trainer-specific attributes
    private String trainerId;
    private String specialization;

    // Constructor
    public Trainer(String name, int age, String phone,
                   String email, String trainerId,
                   String specialization) {

        super(name, age, phone, email);

        this.trainerId = trainerId;
        this.specialization = specialization;
    }

    // Getter methods
    public String getTrainerId() {
        return trainerId;
    }

    public String getSpecialization() {
        return specialization;
    }

    // Setter methods
    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    // Display trainer information
    @Override
    public void displayDetails() {

        System.out.println("\n===== TRAINER DETAILS =====");

        super.displayDetails();

        System.out.println("Trainer ID: " + trainerId);
        System.out.println("Specialization: " + specialization);
    }
}

