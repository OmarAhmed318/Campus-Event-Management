/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.campus_event_managment_project;

/**
 *
 * @author DELL
 */
import java.util.List;

public class StaffPriorityPolicy implements RegistrationPolicy {
    @Override
    public Participant selectNext(List<Participant> waitlist) {
        for (Participant p : waitlist)
            if (p.getCategory().equals("Staff")) return p;
        return waitlist.get(0);               // no staff waiting: fall back to first in line
    }

    @Override
    public String getName() { return "Staff priority"; }
}