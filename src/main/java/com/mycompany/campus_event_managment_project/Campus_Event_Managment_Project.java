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
        DashboardController app = new DashboardController(new EventManagementFacade(), new DashboardView());

        app.section("Setup");
        app.addParticipant(new Student("S1", "Ali", "ali@uni.edu"));
        app.addParticipant(new Student("S2", "Sara", "sara@uni.edu"));
        app.addParticipant(new Student("S3", "Karim", "karim@uni.edu"));
        app.addParticipant(new Staff("T1", "Dr. Hany", "hany@uni.edu"));
        app.createEvent("E1", "Java Workshop", 2, LocalDate.of(2026, 12, 20), true, new FirstComeFirstServedPolicy());
        app.createEvent("E2", "AI Seminar", 1, LocalDate.of(2026, 12, 22), true, new StaffPriorityPolicy());
        app.createEvent("E3", "Robotics Lab", 1, LocalDate.of(2026, 12, 23), false, null);
        app.showEvents();

        app.section("Fill E1 and use the waiting list (Observer + State)");
        app.register("E1", "S1");
        app.register("E1", "S2");
        app.register("E1", "S3");
        app.section("Cancel, first come first served promotion (Strategy 1)");
        app.cancel("E1", "S1");

        app.section("Staff priority promotion (Strategy 2)");
        app.register("E2", "S1");
        app.register("E2", "S3");
        app.register("E2", "T1");
        app.cancel("E2", "S1");

        app.section("Invalid operations");
        app.register("E1", "S2");     // duplicate
        app.cancel("E1", "S1");       // not signed up
        app.register("E3", "S1");
        app.register("E3", "S2");     // full, no waiting list
        app.register("E9", "S1");     // unknown event

        app.section("Undo (Command)");
        app.register("E3", "T1");     // rejected, not added to history
        app.cancel("E1", "S3");
        app.undo();                   // Karim back

        app.section("Close event (State)");
        app.closeEvent("E3");
        app.register("E3", "S3");

        app.showEvents();
        app.showAuditLog();
    }
    
}
