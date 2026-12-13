/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.campus_event_managment_project;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;
import java.util.Collections;
/**
 *
 * @author DELL
 */
public class Campus_Event_Managment_Project {

    public static void main(String[] args) {
      Event workshop = new Event("E1", "Java Workshop", 2,LocalDate.of(2026, 12, 20),  true);

        ParticipantsNotifier notifier = new ParticipantsNotifier();
        AuditLogger audit = new AuditLogger();
        workshop.registerObserver(notifier);
        workshop.registerObserver(audit);

        Participant ali  = new Student("S1", "Ali",  "ali@uni.edu");
        Participant sara = new Student("S2", "Sara", "sara@uni.edu");
        Participant omar = new Staff("T1", "Dr. Omar", "omar@uni.edu");

        System.out.println("--- Register 3 people for 2 seats");
        workshop.register(ali);
        workshop.register(sara);   // last seat -> FULL
        workshop.register(omar);   // goes to waiting list

        System.out.println("\n--- Ali cancels, waiting list moves up");
        workshop.cancel(ali);      // Dr. Omar promoted

        System.out.println("\n--- Invalid operations");
        try {
            workshop.register(sara);
        } catch (RegistrationException ex) {
            System.out.println("Rejected: " + ex.getMessage());
        }
        try {
            workshop.cancel(ali);
        } catch (RegistrationException ex) {
            System.out.println("Rejected: " + ex.getMessage());
        }

        System.out.println("\n--- Audit log");
        for (String entry : audit.getEntries()) System.out.println(entry);

        System.out.println("\nSeats left: " + workshop.getAvailableSeats());
}
    
}
