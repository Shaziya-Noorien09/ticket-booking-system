
package ticket.booking;

import ticket.booking.entities.Train;
import ticket.booking.entities.User;
import ticket.booking.Services.UserBookingService;
import ticket.booking.util.UserServiceUtil;

import java.util.List;
import java.util.Scanner;
import java.util.UUID;

public class App {

    public static void main(String[] args) {

        System.out.println("Running Train Booking System");

        Scanner scanner = new Scanner(System.in);

        int option = 0;

        UserBookingService userBookingService =
                new UserBookingService();

        User loggedInUser = null;

        while(option != 7) {

            System.out.println("\nChoose Option");

            System.out.println("1. Sign Up");
            System.out.println("2. Login");
            System.out.println("3. Fetch My Bookings");
            System.out.println("4. Search Trains");
            System.out.println("5. Book Ticket");
            System.out.println("6. Exit");

            option = scanner.nextInt();

            switch(option) {

                // SIGNUP
                case 1:

                    System.out.println("Enter username");
                    String signupName = scanner.next();

                    System.out.println("Enter password");
                    String signupPassword = scanner.next();

                    User signupUser = new User(
                            signupName,
                            signupPassword,
                            UserServiceUtil.hashPassword(signupPassword),
                            null,
                            UUID.randomUUID().toString()
                    );

                    Boolean signup =
                            userBookingService.signUp(signupUser);

                    if(signup) {

                        System.out.println(
                                "User Registered Successfully");
                    }
                    else {

                        System.out.println(
                                "Signup Failed");
                    }

                    break;

                // LOGIN
                case 2:

                    System.out.println("Enter username");
                    String loginName = scanner.next();

                    System.out.println("Enter password");
                    String loginPassword = scanner.next();

                    loggedInUser = new User();

                    loggedInUser.setName(loginName);

                    loggedInUser.setPassword(loginPassword);

                    userBookingService =
                            new UserBookingService(loggedInUser);

                    Boolean login =
                            userBookingService.loginUser();

                    if(login) {

                        System.out.println("Login Successful");
                    }
                    else {

                        System.out.println("Invalid Credentials");
                    }

                    break;

                // FETCH BOOKINGS
                case 3:

                    if(loggedInUser == null) {

                        System.out.println(
                                "Please login first");

                        break;
                    }

                    userBookingService.fetchBookings();

                    break;

                // SEARCH TRAINS
                case 4:

                    System.out.println(
                            "Enter source station");

                    scanner.nextLine();

                    String source =
                            scanner.nextLine();

                    System.out.println(
                            "Enter destination station");

                    String destination =
                            scanner.nextLine();

                    List<Train> trains =
                            userBookingService
                                    .getTrains(source, destination);

                    if(trains.isEmpty()) {

                        System.out.println(
                                "No Trains Found");
                    }
                    else {

                        for(Train train : trains) {

                            System.out.println(
                                    "Train ID: "
                                            + train.getTrainId());

                            System.out.println(
                                    "Train No: "
                                            + train.getTrainNo());

                            System.out.println(
                                    "Train Name: "
                                            + train.getTrainName());

                            System.out.println(
                                    "From: "
                                            + train.getFromStation());

                            System.out.println(
                                    "To: "
                                            + train.getToStation());

                            System.out.println(
                                    "Departure: "
                                            + train.getDepartureTime());

                            System.out.println(
                                    "----------------------");
                        }
                    }

                    break;


                // BOOK TICKET
                case 5:

                    if(loggedInUser == null) {

                        System.out.println(
                                "Please login first");

                        break;
                    }

                    scanner.nextLine();

                    System.out.println(
                            "Enter Train ID");

                    String trainId =
                            scanner.nextLine();

                    System.out.println(
                            "Enter Source");

                    String bookingSource =
                            scanner.nextLine();

                    System.out.println(
                            "Enter Destination");

                    String bookingDestination =
                            scanner.nextLine();

                    System.out.println(
                            "Enter Travel Date (YYYY-MM-DD)");

                    String travelDate =
                            scanner.nextLine();

                    System.out.println(
                            "Enter Seat Number");

                    int seatNo =
                            scanner.nextInt();

                    Boolean booked =
                            userBookingService.bookTicket(
                                    loggedInUser,
                                    trainId,
                                    bookingSource,
                                    bookingDestination,
                                    travelDate,
                                    seatNo
                            );

                    if(booked) {

                        System.out.println(
                                "Ticket Booked Successfully");
                    }
                    else {

                        System.out.println(
                                "Booking Failed");
                    }

                    break;

                case 6:

                    System.out.println(
                            "Thank You For Using App");

                    return;

                default:

                    System.out.println(
                            "Invalid Option");
            }
        }
    }
}