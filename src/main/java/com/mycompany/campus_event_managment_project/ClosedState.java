/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.campus_event_managment_project;

/**
 *
 * @author DELL
 */
public class ClosedState implements EventState {
    @Override
    public void register(Event e, Participant p) {
        throw new RegistrationClosedException("Event " + e.getId() + " is closed for registration.");
    }
    
    @Override
    public void cancel(Event e, Participant p) {
        throw new RegistrationClosedException("Event " + e.getId() + " is closed. Cancellations are not allowed.");
    }
    
    @Override
    public String getName() {
        return "CLOSED";
    }
}
