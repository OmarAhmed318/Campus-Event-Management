/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.campus_event_managment_project;

/**
 *
 * @author DELL
 */
public class FullState implements EventState {
    @Override
    public void register(Event e, Participant p) {
        e.checkNotDuplicate(p);
        if(!e.isWaitingListAvailable()) {
            throw new EventFullException("Event " + e.getId() + " is full and has no waiting list.");
        }
        e.addToWaitlist(p);
        e.notifyObservers(ChangeType.WAITLISTED, p);
    }
    
    @Override
    public void cancel(Event e, Participant p) {
        if(e.isRegistered(p)) {
            e.removeRegistration(p);
            e.notifyObservers(ChangeType.CANCELLED, p);
            if(e.getWaitlist().isEmpty()) {
                e.setState(new OpenState());
            } else {
                e.promoteFromWaitlist();
            }
        } else if(e.removeFromWaitlist(p)) {
            e.notifyObservers(ChangeType.CANCELLED, p);
        } else {
            throw new InvalidCancellationException(p.getName() + " is not signed up for " + e.getId() + ".");
        }
    }
    
    @Override
    public String getName() {
        return "FULL";
    }
}
