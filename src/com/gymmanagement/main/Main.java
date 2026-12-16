package com.gymmanagement.main;

import com.gymmanagement.model.Member;
import com.gymmanagement.service.MemberService;
import com.gymmanagement.model.MembershipPlan;
import com.gymmanagement.model.MonthlyPlan;
import com.gymmanagement.model.QuarterlyPlan;
import com.gymmanagement.model.YearlyPlan;
import java.util.Scanner;
import com.gymmanagement.model.Payment;
import com.gymmanagement.service.PaymentService;
import com.gymmanagement.service.TrainerService;
import com.gymmanagement.model.Trainer;

public class Main {
    public static int readInt(Scanner scanner, String message) {

        while (true) {

            System.out.print(message);
            String input = scanner.nextLine();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        MemberService memberService = new MemberService();
        PaymentService paymentService = new PaymentService();
        TrainerService trainerService = new TrainerService();

        boolean running = true;

        while (running) {

            System.out.println("\n===== GYM MANAGEMENT SYSTEM =====");
            System.out.println("1. Register New Member");
            System.out.println("2. View All Members");
            System.out.println("3. Search Member");
            System.out.println("4. Update Member");
            System.out.println("5. Delete Member");
            System.out.println("6. Manage Membership Plans");
            System.out.println("7. Record Payment");
            System.out.println("8. View All Payments");
            System.out.println("9. Manage Trainers");
            System.out.println("10. Overall Reports");
            System.out.println("0. Exit");

            System.out.print("Choose an option: ");
            String choice = scanner.nextLine();

            switch (choice) {

                case "1":
                    System.out.print("Enter name: ");
                    String name = scanner.nextLine();

                    int age =  readInt(scanner, "Enter age: ");

                    System.out.print("Enter phone: ");
                    String phone = scanner.nextLine();

                    System.out.print("Enter email: ");
                    String email = scanner.nextLine();

                    System.out.print("Enter member ID: ");
                    String memberId = scanner.nextLine();

                    String plan;

                    while (true) {

                        System.out.println("\n===== CHOOSE MEMBERSHIP PLAN =====");
                        System.out.println("1. Monthly - €30");
                        System.out.println("2. Quarterly - €80");
                        System.out.println("3. Yearly - €300");

                        System.out.print("Choose a plan: ");
                        String planChoice = scanner.nextLine();

                        switch (planChoice) {

                            case "1":
                                plan = "Monthly";
                                break;

                            case "2":
                                plan = "Quarterly";
                                break;

                            case "3":
                                plan = "Yearly";
                                break;

                            default:
                                System.out.println("Invalid choice. Please try again.");
                                continue;
                        }

                        break;
                    }

                    Member member = new Member(
                            name, age, phone, email, memberId, plan
                    );

                    memberService.addMember(member);
                    break;

                case "2":
                    memberService.viewAllMembers();
                    break;

                case "3":
                    System.out.print("Enter member ID to search: ");
                    String searchId = scanner.nextLine();

                    Member found = memberService.searchMember(searchId);

                    if (found != null) {
                        found.displayDetails();
                    } else {
                        System.out.println("Member not found.");
                    }
                    break;

                case "4":
                    System.out.print("Enter member ID: ");
                    String updateId = scanner.nextLine();

                    System.out.print("Enter new membership plan: ");
                    String newPlan = scanner.nextLine();

                    memberService.updateMember(updateId, newPlan);
                    break;

                case "5":
                    System.out.print("Enter member ID to delete: ");
                    String deleteId = scanner.nextLine();

                    memberService.deleteMember(deleteId);
                    break;

                case "6":
                    System.out.println("\n===== MEMBERSHIP PLANS =====");

                    MembershipPlan monthly = new MonthlyPlan();
                    MembershipPlan quarterly = new QuarterlyPlan();
                    MembershipPlan yearly = new YearlyPlan();

                    monthly.displayPlanDetails();

                    System.out.println("----------------------");

                    quarterly.displayPlanDetails();

                    System.out.println("----------------------");

                    yearly.displayPlanDetails();

                    break;
                case "7":
                    System.out.println("Enter payment ID: ");
                    String paymentId = scanner.nextLine();

                    System.out.println("Enter member ID: ");
                    String paymentMemberId = scanner.nextLine();

                    Member paymentMember = memberService.searchMember(paymentMemberId);

                    if (paymentMember == null) {
                        System.out.println("Member not found. No payment recorded. ");
                        break;

                    }
                    System.out.println("Enter amount: ");
                    double amount;

                    try {
                        amount = Double.parseDouble(scanner.nextLine());
                        if(amount<=0) {
                            System.out.println("Amount is invalid. ");
                            break;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid payment amount. ");
                        break;
                    }

                    System.out.print("Enter payment date (DD/MM/YYYY): ");
                    String paymentDate = scanner.nextLine();

                    System.out.print("Enter payment method (Cash/Card): ");
                    String paymentMethod = scanner.nextLine();

                    Payment payment = new Payment(paymentId, paymentMemberId, amount, paymentDate, paymentMethod);

                    paymentService.recordPayment(payment);
                    payment.displayPaymentDetails();

                    break;
                case "8":

                    paymentService.viewAllPayments();

                    break;
                case "9":
                    System.out.println("\n=====TRAINER MANAGEMENT======");
                    System.out.println("1. Register Trainer");
                    System.out.println("2. View all Trainers");
                    System.out.println("3. Search Trainer");
                    System.out.println("4. Delete Trainer");

                    System.out.println("Choose an option: ");
                    String trainerChoice = scanner.nextLine();

                    switch (trainerChoice) {
                        case "1":
                            System.out.print("Enter trainer name: ");
                            String trainerName = scanner.nextLine();

                            int trainerAge = readInt(scanner, "Enter trainer age: ");

                            System.out.print("Enter phone: ");
                            String trainerPhone = scanner.nextLine();

                            System.out.print("Enter email: ");
                            String trainerEmail = scanner.nextLine();

                            System.out.print("Enter trainer ID: ");
                            String trainerId = scanner.nextLine();

                            System.out.print("Enter specialization: ");
                            String specialization = scanner.nextLine();

                            Trainer trainer = new Trainer(trainerName, trainerAge, trainerPhone, trainerEmail, trainerId, specialization);
                            trainerService.addTrainer(trainer);
                            break;
                        case "2":
                            trainerService.viewAllTrainers();
                            break;
                        case "3":
                            System.out.print("Enter trainer ID: ");
                            String searchTrainerId = scanner.nextLine();

                            Trainer foundTrainer = trainerService.searchTrainer(searchTrainerId);
                            if (foundTrainer != null) {
                                foundTrainer.displayDetails();
                            } else {
                                System.out.println("No Trainer found");
                            }
                            break;
                        case "4":
                            System.out.println("Enter trainer ID: ");
                            String deleteTrainerId = scanner.nextLine();

                            trainerService.deleteTrainer(deleteTrainerId);
                            break;
                        default:
                            System.out.println("Invalid trainer option");
                    }
                        break;
                case "10":
                    System.out.println("\n====GYM MANAGEMENT REPORT ====");
                    System.out.println("Total Members: "+
                            + memberService.getTotalMembers());
                    System.out.println("Total Trainers: " +
                            trainerService.getTotalTrainers());
                    System.out.println("Total Payments: " +
                            paymentService.getTotalPayments());
                    System.out.println("Total Revenue: $" + paymentService.getTotalRevenue());
                    break;

                case "0":
                    running = false;
                    System.out.println("Thank you for using Gym Management System!");
                    break;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }

        scanner.close();

    }
}

