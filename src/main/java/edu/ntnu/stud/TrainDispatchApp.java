package edu.ntnu.stud;

import java.time.LocalTime;
import java.util.Scanner;

public class TrainDispatchApp {
  private static final int CHANGE_TIME = 1;
  private static final int DISPLAY_DEPARTURE_TABLE = 2;
  private static final int REGISTER_NEW_TRAIN_DEPARTURE = 3;
  private static final int ASSIGN_TRACK = 4;
  private static final int REASSIGN_TRACK = 5;
  private static final int ADD_DELAY_TO_TRAIN = 6;
  private static final int FIND_TRAIN_BASED_ON_TRAIN_NUMBER = 7;
  private static final int FIND_TRAINS_BASED_ON_DESTINATION = 8;
  private static final int EXIT_PROGRAM = 9;
  
  private static TrainDepartureRegister trainDepartureRegister;
  private static Scanner scanner;
  
  private static TrainLines[] trainLines;
  
  public static String menu() {
    return """
        To make changes to the departure table, please select one of the options below
        1. Set time
        2. Display departure table.
        3. Register new train departure
        4. Assign track
        5. Reassign track
        6. Add delay to train
        7. Find train based on train number
        8. Find trains based on destination
        9. Exit program
        
        -----------------------------------------------------
        """;
  }
  
  public static void init() {
    ValidityManager validityManager = new ValidityManager();
    trainDepartureRegister = new TrainDepartureRegister(LocalTime.of(0, 0), validityManager);
    scanner = new Scanner(System.in);
    trainLines = TrainLines.values();
  }
  
  public static void start() {
    trainDepartureRegister.addTrainDeparture(113, "Barcelona", trainLines[1],
        1, LocalTime.of(10, 30), 0);
    trainDepartureRegister.addTrainDeparture(114, "London", trainLines[5],
        2, LocalTime.of(11, 45), 0);
    trainDepartureRegister.addTrainDeparture(115, "Rome", trainLines[2],
        3, LocalTime.of(12, 0), 0);
    trainDepartureRegister.addTrainDeparture(116, "Paris", trainLines[7],
        4, LocalTime.of(13, 15), 0);
    
    System.out.println(trainDepartureRegister);
    
  }
  
  public static void run() {
    System.out.println("Welcome to the train dispatch system operator. To begin, please set the time.");
    int choice;
    do {
      System.out.println("Please select an option below.");
      System.out.println(menu());
      choice = scanner.nextInt();
      
      switch (choice) {
        case CHANGE_TIME:
          try {
            System.out.println("To set the time, please enter the time in 24h format (HH:MM):");
            String time = scanner.next();
            String[] splitTime =  time.split(":");
            int hour = Integer.parseInt(splitTime[0]);
            int minute = Integer.parseInt(splitTime[1]);
            trainDepartureRegister.setTime(LocalTime.of(hour, minute));
            System.out.println("Time changed!");
          } catch (Exception e) {
            System.out.println("Error: " + e + "Please try again.");
          }
          break;
        case DISPLAY_DEPARTURE_TABLE:
          System.out.println(trainDepartureRegister);
          break;
        case REGISTER_NEW_TRAIN_DEPARTURE:
          try {
            System.out.println("To register a new train departure, please enter the following details:");
            System.out.println("Train number:");
            int trainNumber2 = scanner.nextInt();
            
            System.out.println("Destination:");
            String destination2 = scanner.nextLine();
            
            System.out.println("Line:");
            int line2 = scanner.nextInt();
            
            System.out.println("Track:");
            int track2 = scanner.nextInt();
            
            System.out.println("Departure time in 24h format (HH:MM):");
            String time2 = scanner.next();
            String[] splitTime2 = time2.split(":");
            int hour2 = Integer.parseInt(splitTime2[0]);
            int minute2 = Integer.parseInt(splitTime2[1]);
            
            System.out.println("Delay in minutes:");
            int delay2 = scanner.nextInt();
            
            trainDepartureRegister.addTrainDeparture(trainNumber2, destination2, trainLines[line2],
                track2, LocalTime.of(hour2, minute2), delay2);
            System.out.println("Train departure added!");
          } catch (Exception e) {
            System.out.println("Error: " + e + "Please try again.");
          }
          break;
        
        case ASSIGN_TRACK:
          try {
            System.out.println("To assign a track to a train, please enter the following details:");
            System.out.println("Train number:");
            int trainNumber3 = scanner.nextInt();
            
            System.out.println("Track number:");
            int trackNumber3 = scanner.nextInt();
            
            trainDepartureRegister.getTrainDepartureFromNumber(trainNumber3).setTrack(trackNumber3);
            System.out.println("Track assigned!");
          } catch (Exception e) {
            System.out.println("Error: " + e + "Please try again.");
          }
          break;
          
        case REASSIGN_TRACK:
          try {
            System.out.println("To reassign a track to a train, please enter the following details:");
            System.out.println("Train number:");
            int trainNumber4 = scanner.nextInt();
            
            System.out.println("Track number:");
            int trackNumber4 = scanner.nextInt();
            
            trainDepartureRegister.removeTrack(trainNumber4);
            trainDepartureRegister.updateTrack(trackNumber4, trainNumber4);
            System.out.println("Track reassigned!");
          } catch (Exception e) {
            System.out.println("Error: " + e + "Please try again.");
          }
          break;
        case ADD_DELAY_TO_TRAIN:
          try {
            System.out.println("To add a delay to a train, please enter the following details:");
            System.out.println("Train number:");
            int trainNumber5 = scanner.nextInt();
            
            System.out.println("Delay in minutes:");
            int delayMinutes5 = scanner.nextInt();
            
            trainDepartureRegister.updateDelay(delayMinutes5, trainNumber5);
            System.out.println("Delay added!");
          } catch (Exception e) {
            System.out.println("Error: " + e + "Please try again.");
          }
          break;
          
        case FIND_TRAIN_BASED_ON_TRAIN_NUMBER:
          try {
            System.out.println("To search for a train based on its number, please enter the following details");
            System.out.println("Train number:");
            int trainNumber6 = scanner.nextInt();
            
            System.out.println(trainDepartureRegister.getTrainDepartureFromNumber(trainNumber6));
          } catch (Exception e) {
            System.out.println("Error: " + e + "Please try again.");
          }
          break;
          
        case FIND_TRAINS_BASED_ON_DESTINATION:
          try {
            System.out.println("To search for trains based on destination, please enter the following details");
            System.out.println("Destination:");
            String destination6 = scanner.nextLine();
            
            System.out.println(trainDepartureRegister.getTrainDepartureFromDestination(destination6));
          } catch (Exception e) {
            System.out.println("Error: " + e + "Please try again.");
          }
          break;
          
        default:
          System.out.println("Invalid choice. Please select one of the options shown.");
          System.out.print("Please enter your choice: ");
          choice = scanner.nextInt();
        }
      } while (choice != EXIT_PROGRAM);
    System.out.println("Thank you for using the train dispatch system operator. Goodbye!");
    scanner.close();
    System.exit(0);
    }
  
  public static void main(String[] args) {
    init();
    start();
    run();
  }
}
