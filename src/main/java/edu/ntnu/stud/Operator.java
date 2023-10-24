package edu.ntnu.stud;

import java.util.Scanner;

public class Operator {
    public static String operatorMenu() {
        return "To make changes to the departure table, please select one of the options below\n" +
                "1. Display departure table" +
                "2. Add new departure\n" +
                "3. Assign track\n" +
                "4. Add delay to train\n" +
                "5. Find train based on train number\n" +
                "6. Find train based on destination\n" +
                "7. Change time\n" +
                "8. Exit program\n" +
                "\n-----------------------------------------------------\n";
    }

    public static void main(String[] args) {
        int choice;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to the train operator menu. To begin, please enter the local time in 24h format");
        System.out.print("Set the hour: ");
        int hour = scanner.nextInt();
        System.out.print("Set the minute: ");
        int minute = scanner.nextInt();

        System.out.println("Great! Here is the current departure table:");
        TrainDeparture trainDeparture = new TrainDeparture(hour, minute);
        System.out.println(trainDeparture.displayTable());
       do {
            System.out.println(operatorMenu());
            System.out.print("Please enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.println(trainDeparture.displayTable());
                    break;
                case 2:
                    System.out.println("To add a new departure, please enter the following details:");
                    System.out.println("Delay in minutes: ");
                    int delay = scanner.nextInt();
                    System.out.println("Destination: ");
                    String destination = scanner.nextLine();
                    System.out.println("Track (to postpone track assignment, enter 0): ");
                    int track = scanner.nextInt();

                    trainDeparture.addDeparture(delay, destination, track);
                    break;
                case 3:
                    System.out.println("To assign a track to a train, please enter the following details:");
                    System.out.println("Train number: ");
                    int trainNumber = scanner.nextInt();
                    System.out.println("Track number: ");
                    int trackNumber = scanner.nextInt();

                    trainDeparture.updateTrack(trainNumber, trackNumber);
                    break;
                case 4:
                    System.out.println("To add a delay to a train, please enter the following details:");
                    System.out.println("Train number: ");
                    int trainNumber = scanner.nextInt();
                    System.out.println("Delay in minutes: ");
                    int delayMinutes = scanner.nextInt();

                    trainDeparture.updateDelay(trainNumber, delayMinutes);
                    break;
                case 5://Find train based on train number
                    System.out.println("To search for a train based on its number, please enter the following details");
                    System.out.println("Train number: ");
                    int trainNumber = scanner.nextInt();
                    System.out.println(trainDeparture.getTrainfromNumber(trainNumber)));
                    break;
                case 6: //Find train based on destination
                    System.out.println("To search for trains based on destination, please enter the following details");
                    System.out.println("Destination: ");
                    int destination = scanner.nextInt();
                    System.out.println(trainDeparture.getTrainsfromDestination(destination)));
                    break;
                case 7:
                    System.out.println("To change the time, please enter the following details:");
                    System.out.print("Set the hour: ");
                    int newHour = scanner.nextInt();
                    System.out.print("Set the minute: ");
                    int newMinute = scanner.nextInt();
                    System.out.println("Great! You have set the time to " + trainDeparture.getTime());
                    break;
                default:
                    if (choice != 8) {
                        System.out.println("Invalid choice. Please select one of the options shown.");
                        System.out.println("\n-----------------------------------------------------\n");
                    }
            }
        } while (choice != 8);
        System.out.println("Operator menu closed. Goodbye!");
        scanner.close();
        System.exit(0);
    }
}

