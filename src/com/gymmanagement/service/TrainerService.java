package com.gymmanagement.service;
import com.gymmanagement.model.Trainer;
import java.util.ArrayList;

public class TrainerService {

    private ArrayList<Trainer> trainers = new ArrayList<>();

    // Register a trainer
    public void addTrainer(Trainer trainer) {
        if (searchTrainer(trainer.getTrainerId()) != null) {
            System.out.println("Trainer ID already exists.");
            return;
        }

        trainers.add(trainer);
        System.out.println("Trainer registered successfully!");
    }

    // View all trainers
    public void viewAllTrainers() {

        if (trainers.isEmpty()) {
            System.out.println("No trainers registered yet.");
            return;
        }

        for (Trainer trainer : trainers) {
            trainer.displayDetails();
            System.out.println("----------------------");
        }
    }

    // Search for a trainer
    public Trainer searchTrainer(String trainerId) {

        for (Trainer trainer : trainers) {

            if (trainer.getTrainerId().equalsIgnoreCase(trainerId)) {
                return trainer;
            }
        }

        return null;
    }

    // Delete a trainer
    public void deleteTrainer(String trainerId) {

        Trainer trainer = searchTrainer(trainerId);

        if (trainer != null) {
            trainers.remove(trainer);
            System.out.println("Trainer deleted successfully!");
        } else {
            System.out.println("Trainer not found.");
        }
    }
    public int getTotalTrainers() {
        return trainers.size();
    }

}


