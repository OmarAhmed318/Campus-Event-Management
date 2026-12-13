/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.campus_event_managment_project;

/**
 *
 * @author DELL
 */
public class ParticipantsNotifier implements EventObserver {
    @Override
    public void update(Event e, ChangeType t, Participant p) {
        String message = buildMessage(e, t);
        if (p != null) {
            System.out.println("[Notify " + p.getEmail() + "] " + message);
        } else {                                   // event-wide: tell everyone registered
            for (Participant r : e.getRegisteredParticipants())
                System.out.println("[Notify " + r.getEmail() + "] " + message);
        }
    }
    
    private String buildMessage(Event e, ChangeType t) {
        String title = "\"" + e.getTitle() + "\"";
        switch (t) {
            case REGISTERED: return "You are registered for " + title + " on " + e.getDate() + ".";
            case WAITLISTED: return title + " is full. You have been added to the waiting list.";
            case CANCELLED:  return "Your registration for " + title + " has been cancelled.";
            case PROMOTED:   return "A seat opened up. You moved from the waiting list into " + title + ".";
            case FULL:       return title + " is now full.";
            case CLOSED:     return "Registration for " + title + " is now closed.";
            default:         return title + " was updated.";
        }
    }
}
