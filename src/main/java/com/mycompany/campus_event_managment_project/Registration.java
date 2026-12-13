/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.campus_event_managment_project;

import java.time.LocalDate;

/**
 *
 * @author DELL
 */
public class Registration {
    private final Participant participant;
    private final LocalDate date;

    public Registration(Participant participant, LocalDate date) {
        this.participant = participant;
        this.date = date;
    }

    public Participant getParticipant() {
        return participant;
    }

    public LocalDate getDate() {
        return date;
    }
    
    
    
}
