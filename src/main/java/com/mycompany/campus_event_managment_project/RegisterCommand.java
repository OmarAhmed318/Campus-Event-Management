/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.campus_event_managment_project;

/**
 *
 * @author DELL
 */
public class RegisterCommand implements Command{
    private final Event event;
    private final Participant participant;

    public RegisterCommand(Event event, Participant participant) {
        if (event == null || participant == null) throw new IllegalArgumentException("event and participant are required");
        this.event = event;
        this.participant = participant;
    }

    @Override
    public void execute() { event.register(participant); }

    @Override
    public void undo() { event.cancel(participant); }

    @Override
    public String getDescription() { return "Register " + participant.getName() + " for " + event.getId(); }
}
