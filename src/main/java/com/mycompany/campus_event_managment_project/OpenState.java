/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.campus_event_managment_project;

/**
 *
 * @author DELL
 */
public class OpenState implements EventState {
    @Override
    public void register(Event e, Participant p) {
        e.checkNotDuplicate(p);
        e.addRegistration(p);
        e.notifyObservers(ChangeType.REGISTERED, p);
        if(e.getAvailableSeats() == 0) {
            e.setState(new FullState());
            e.notifyObservers(ChangeType.FULL, null);
        }
    }
    
    @Override
    public void cancel(Event e, Participant p) {
        if(!e.isRegistered(p)) {
            throw new InvalidCancellationException(p.getName() + " is not signed up for " + e.getId() + ".");
        }
        e.removeRegistration(p);
        e.notifyObservers(ChangeType.CANCELLED, p);
    }
    
    @Override
    public String getName() {
        return "OPEN";
    }
}
