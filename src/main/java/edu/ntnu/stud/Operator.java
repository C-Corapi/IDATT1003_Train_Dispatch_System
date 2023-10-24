package edu.ntnu.stud;

import java.util.Scanner;

public class Operator {
    public static String operatorMenu() {
        return "To make changes to the departure table, please select one of the options below\n" +
                "1. Add new train\n" +
                "2. Add delay to train\n" +
                "3. Change time\n" +
                "4. Exit program\n" +
                "\n-----------------------------------------------------\n";
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to the train operator menu. To begin, please set the local time in 24h format");
        System.out.print("Set the hour: ");
        int hour = scanner.nextInt();
        System.out.print("Set the minute: ");
        int minute = scanner.nextInt();

        System.out.println("Great! Here is the current departure table:");
        TrainDeparture trainDeparture = new TrainDeparture(hour, minute);
        System.out.println(trainDeparture.displayTable());
        while (true) {
            System.out.println(operatorMenu());
            System.out.print("Please enter your choice: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case (1):
                    System.out.println("You have chosen to add a new train, please enter the following details:");
                    System.out.println("Enter the delay in minutes: ");
                    int delay = scanner.nextInt();
                    System.out.println("Enter the destination: ");
                    String destination = scanner.nextLine();

                    trainDeparture.addDeparture(delay, destination);
                    System.out.println(trainDeparture.displayTable());
                    break;
                case (2):
                    System.out.println("You have chosen to add a delay to a train, please enter the following details:");
                    System.out.println("Enter the train number: ");
                    int trainNumber = scanner.nextInt();
                    System.out.println("Enter the delay in minutes: ");
                    int delayMinutes = scanner.nextInt();

                    trainDeparture.updateDelay(trainNumber, delayMinutes);
                    System.out.println(trainDeparture.displayTable());
                    break;
                case (3):
                    System.out.println("You have chosen to change the time, please enter the following details:");
                    System.out.print("Set the hour: ");
                    int newHour = scanner.nextInt();
                    System.out.print("Set the minute: ");
                    int newMinute = scanner.nextInt();

                    System.out.println("Great! Here is the current departure table:");
                    trainDeparture.updateTime(newHour, newMinute);
                    System.out.println(trainDeparture.displayTable());
                    break;
                case (4):
                    System.out.println("Goodbye!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice. Please select one of the options shown.");
                    System.out.println("-----------------------------------------------------\n");
            }
        }
    }
}

