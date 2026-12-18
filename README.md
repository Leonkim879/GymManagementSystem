# Gym Management System
This is a Java-based language console application developed using Java IntelliJ to help perform gym management services easily and in a well organised format.
This Gym Management System helps manage a variety of gym basic operations by using a menu that allows the user to select from different features.

## Features

The system includes the following features:

- Register, view, search, update and delete gym members.
- Prevent duplicate member IDs.
- Choose between monthly, quarterly and yearly membership plans.
- View membership prices and durations.
- Record payments for existing members.
- View all recorded payments and calculate total revenue.
- Register, view, search and delete trainers.
- Generate a report showing the total number of members, trainers, payments and revenue.

## Technologies Used

- Java Language
- IntelliJ IDEA
- ArrayList for storing information while the program is running
- GitHub for version control

## Object-Oriented Programming Principles

The project uses several object-oriented programming concepts:

- **Encapsulation:** Attributes are private and accessed through getter and setter methods.
- **Inheritance:** Member and Trainer inherit common information from the Person class.
- **Abstraction:** MembershipPlan is an abstract class used as the base for the different membership plans.
- **Polymorphism:** The different membership plans can be handled using the MembershipPlan type.
- **Method Overriding:** Subclasses provide their own implementations of methods such as `calculatePrice()` and `displayDetails()`.

## Project Structure

This Advanced Programming project is divided into packages to keep the classes organised.

- `com.gymmanagement.main` – Contains the Main class, which runs the application and displays the menu.
- `com.gymmanagement.model` – Contains the classes for members, trainers, payments and membership plans.
- `com.gymmanagement.service` – Contains the classes that manage members, trainers and payments.
- `com.gymmanagement.util` – Created for utility-related functionality.

## How to Run

The following shows steps on how to run the console application.

1. Download the gym management service repository.
2. Open the project in IntelliJ IDEA.
3. Ensure the project is configured with a compatible JDK.
4. Open `Main.java`.
5. Run the `main()` method.
6. Use the console menu to select the different options to perform in the gym management system.

## Faced Challenges

The application currently stores information using ArrayLists thus meaning that the data is stored temporarily while running the program and is lost when the application is closed.

The application also uses a console interface and is not well detailed with a variety of functions including attendance management or membership tracking management.

## Future Improvements

In the future, the system could be improved by adding a database to save information permanently, creating a graphical user interface, adding attendance tracking and including membership plan tracking.

## Author
LEON KIMUTAI LANGAT.

**Name:** [Your Name]  
**Student ID:** [Your Student ID]
