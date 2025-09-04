package com.events.types.privates;

import com.events.score.Event;

import java.util.Scanner;

public class PrivateEvent extends Event {
    private String organizerName;
    private boolean isInvitationOnly;

    public PrivateEvent(){}

    public PrivateEvent(String eventId, String eventName, String location, String eventDate, int expectedParticipants, String organizerName, boolean isInvitationOnly) {
        super(eventId, eventName, location, eventDate, expectedParticipants);
        this.organizerName = organizerName;
        this.isInvitationOnly = isInvitationOnly;
    }

    public boolean isInvitationOnly() {
        return isInvitationOnly;
    }

    public void setInvitationOnly(boolean invitationOnly) {
        isInvitationOnly = invitationOnly;
    }

    public String getOrganizerName() {
        return organizerName;
    }

    public void setOrganizerName(String organizerName) {
        this.organizerName = organizerName;
    }

    @Override
    public void input(){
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
        System.out.print("Enter Organizer Name: ");
        this.organizerName = scanner.nextLine();
        System.out.print("Is Invitation Only? (true/false): ");
        this.isInvitationOnly = scanner.nextBoolean();
        scanner.nextLine();
    }

    @Override
    public void display(){
        System.out.println("Event ID: " + eventId);
        System.out.println("Event Name: " + eventName);
        System.out.println("Location: " + location);
        System.out.println("Event Date: " + eventDate);
        System.out.println("Expected Participants: " + expectedParticipants);
        System.out.println("Organizer Name: " + organizerName);
        System.out.println("Invitation Only: " + isInvitationOnly);
        System.out.println("Estimated Event Cost: " + calculateEstimatedCost() + " VND");
    }

    public double calculateEstimatedCost(){
        double costPerParticipant = isInvitationOnly ? 100000 : 50000;
        return expectedParticipants * costPerParticipant;
    }

}
