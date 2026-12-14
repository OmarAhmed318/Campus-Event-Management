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

public class DashboardView {
    public void showEvents(List<Event> events) {
        System.out.println("\n=== Events ===");
        System.out.printf("%-4s %-16s %-11s %-6s %-6s %-9s %s%n", "ID", "Title", "Date", "Cap", "Free", "Waiting", "Status");
        for (Event e : events) {
            System.out.printf("%-4s %-16s %-11s %-6d %-6d %-9d %s%n", e.getId(), e.getTitle(), e.getDate(),
                    e.getCapacity(), e.getAvailableSeats(), e.getWaitlist().size(), e.getStatus());
        }
    }
    
    public void showAuditLog(List<String> entries) {
        System.out.println("\n=== Audit log ===");
        for (String entry : entries) System.out.println(entry);
    }
    
    public void showMessage(String msg) { System.out.println("[OK] " + msg); }
    public void showError(String msg)   { System.out.println("[REJECTED] " + msg); }
    public void showSection(String title) { System.out.println("\n--- " + title); }
}
