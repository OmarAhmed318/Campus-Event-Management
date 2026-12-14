/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.campus_event_managment_project;

/**
 *
 * @author DELL
 */
import java.time.LocalDate;

public class DashboardController {
    private DashboardView view;
    private EventManagementFacade model;
    private CommandInvoker invoker;
    private int choice;

    public DashboardController(EventManagementFacade model, DashboardView view) {
        if (model == null || view == null) throw new IllegalArgumentException("model and view are required");
        this.view = view;
        this.model = model;
    }
    
    public void createEvent(String id, String title, int capacity, LocalDate date,
                            boolean waitingList, RegistrationPolicy policy) {
        handle(() -> model.createEvent(id, title, capacity, date, waitingList, policy),
               "Created " + id + " (" + title + ", " + capacity + " seats)");
    }
    
    public void addParticipant(Participant p) {
        handle(() -> model.addParticipant(p), "Added participant " + p.getName());
    }
    
    public void register(String eventId, String participantId) {
        handle(() -> model.register(eventId, participantId), participantId + " -> " + eventId + " processed");
    }
    
    public void cancel(String eventId, String participantId) {
        handle(() -> model.cancel(eventId, participantId), participantId + " cancelled from " + eventId);
    }
    
    public void undo()                  { handle(model::undoLast, "Last action undone"); }
    public void closeEvent(String id)   { handle(() -> model.closeEvent(id), id + " closed"); }
    public void showEvents()            { view.showEvents(model.listEvents()); }
    public void showAuditLog()          { view.showAuditLog(model.getAuditLog()); }
    public void section(String title)   { view.showSection(title); }
    
    private void handle(Runnable action, String successMsg) {
        try {
            action.run();
            view.showMessage(successMsg);
        } catch (RegistrationException | IllegalArgumentException | IllegalStateException ex) {
            view.showError(ex.getMessage());
        }
    }
}
