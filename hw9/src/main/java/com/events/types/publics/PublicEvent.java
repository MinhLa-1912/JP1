package com.events.types.publics;

import com.events.score.Event;
import java.util.Scanner;

public class PublicEvent extends Event {
    private double ticketPrice;
    private int minAgeRequirement;

    // Default constructor
    public PublicEvent() {
        super();
    }

    // Constructor with all parameters
    public PublicEvent(String eventID, String eventName, String location, String eventDate, int expectedParticipants,
                       double ticketPrice, int minAgeRequirement) {
        super(eventID, eventName, location, eventDate, expectedParticipants);
        this.ticketPrice = ticketPrice;
        this.minAgeRequirement = minAgeRequirement;
    }

    // Getter and Setter methods
    public double getTicketPrice() {
        return ticketPrice;
    }

    public void setTicketPrice(double ticketPrice) {
        this.ticketPrice = ticketPrice;
    }

    public int getMinAgeRequirement() {
        return minAgeRequirement;
    }

    public void setMinAgeRequirement(int minAgeRequirement) {
        this.minAgeRequirement = minAgeRequirement;
    }

    // Implement input method
    @Override
    public void input() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Event ID: ");
        this.eventId = scanner.nextLine();
        System.out.print("Enter Event Name: ");
        this.eventName = scanner.nextLine();
        System.out.print("Enter Location: ");
        this.location = scanner.nextLine();
        System.out.print("Enter Event Date (YYYY-MM-DD): ");
        this.eventDate = scanner.nextLine();
        System.out.print("Enter Expected Participants: ");
        this.expectedParticipants = scanner.nextInt();
        scanner.nextLine(); // Clear buffer
        System.out.print("Enter Ticket Price: ");
        this.ticketPrice = scanner.nextDouble();
        scanner.nextLine(); // Clear buffer
        System.out.print("Enter Minimum Age Requirement: ");
        this.minAgeRequirement = scanner.nextInt();
        scanner.nextLine(); // Clear buffer
    }

    // Implement display method
    @Override
    public void display() {
        System.out.println("Event ID: " + eventId);
        System.out.println("Event Name: " + eventName);
        System.out.println("Location: " + location);
        System.out.println("Event Date: " + eventDate);
        System.out.println("Expected Participants: " + expectedParticipants);
        System.out.println("Ticket Price: $" + ticketPrice);
        System.out.println("Minimum Age Requirement: " + minAgeRequirement);
    }
}