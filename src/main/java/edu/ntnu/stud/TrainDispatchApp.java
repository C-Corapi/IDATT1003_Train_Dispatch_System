package edu.ntnu.stud;

import java.util.Scanner;

/**
 * This is the main class for the train dispatch application.
 */
public class TrainDispatchApp {
  // TODO: Fill in the main method and any other methods you need.
  public static void main(String[] args) {
      int choice;
      Scanner scanner = new Scanner(System.in);
      System.out.println("Welcome to the train operator menu. To begin, please enter the local time in 24h format");
      System.out.print("Set the hour: ");
      int initialHour = scanner.nextInt();
      System.out.print("Set the minute: ");
      int initialMinute = scanner.nextInt();

      System.out.println("Great! Here is the current departure table:");
      Operator operator = new Operator(initialHour, initialMinute);
      System.out.println(operator.getDisplay());
      do {
          System.out.println(Operator.operatorMenu());
          System.out.print("Please enter your choice: ");
          choice = scanner.nextInt();

          switch (choice) {
              case 1:
                  System.out.println(operator.getDisplay());
                  break;
              case 2:
                  System.out.println("To add a new departure, please enter the following details:");
                  System.out.println("Delay in minutes: ");
                  int delay2 = scanner.nextInt();
                  System.out.println("Destination: ");
                  String destination2 = scanner.nextLine();
                  System.out.println("Track (to postpone track assignment, enter 0): ");
                  int track2 = scanner.nextInt();

                  operator.addDeparture(delay2, destination2, track2);
                  break;
              case 3:
                  System.out.println("To assign a track to a train, please enter the following details:");
                  System.out.println("Train number: ");
                  int trainNumber3 = scanner.nextInt();
                  System.out.println("Track number: ");
                  int trackNumber3 = scanner.nextInt();

                  operator.updateTrack(trainNumber3, trackNumber3);
                  break;
              case 4:
                  System.out.println("To add a delay to a train, please enter the following details:");
                  System.out.println("Train number: ");
                  int trainNumber4 = scanner.nextInt();
                  System.out.println("Delay in minutes: ");
                  int delayMinutes4 = scanner.nextInt();

                  operator.updateDelay(trainNumber4, delayMinutes4);
                  break;
              case 5://Find train based on train number
                  System.out.println("To search for a train based on its number, please enter the following details");
                  System.out.println("Train number: ");
                  int trainNumber5 = scanner.nextInt();
                  System.out.println(operator.getTrainfromNumber(trainNumber5));
                  break;
              case 6: //Find train based on destination
                  System.out.println("To search for trains based on destination, please enter the following details");
                  System.out.println("Destination: ");
                  String destination6 = scanner.nextLine();
                  System.out.println(operator.getTrainsfromDestination(destination6));
                  break;
              case 7:
                  System.out.println("To change the time, please enter the following details:");
                  System.out.print("Set the hour: ");
                  int hour7 = scanner.nextInt();
                  System.out.print("Set the minute: ");
                  int minute7 = scanner.nextInt();
                  operator.updateTime(hour7, minute7);
                  System.out.println("Great! You have set the time to " + Operator.getTime());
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
