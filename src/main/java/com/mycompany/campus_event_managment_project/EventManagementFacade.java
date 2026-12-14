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
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class EventManagementFacade {
    private final Map<String, Event> events = new LinkedHashMap<>();
    private final Map<String, Participant> participants = new LinkedHashMap<>();
    private final ParticipantsNotifier notifier = new ParticipantsNotifier();
    private final AuditLogger audit = new AuditLogger();
    private final CommandInvoker invoker = new CommandInvoker();

    // ---------- setup
    public Event createEvent(String id, String title, int capacity, LocalDate date,
                             boolean waitingListAvailable, RegistrationPolicy policy) {
        if (events.containsKey(id)) throw new IllegalArgumentException("Event " + id + " already exists.");
        Event e = new Event(id, title, capacity, date, waitingListAvailable);
        if (policy != null) e.setPolicy(policy);
        e.registerObserver(notifier);
        e.registerObserver(audit);
        events.put(e.getId(), e);
        return e;
    }

    public void addParticipant(Participant p) {
        if (p == null) throw new IllegalArgumentException("participant must not be null");
        if (participants.containsKey(p.getId()))
            throw new IllegalArgumentException("Participant " + p.getId() + " already exists.");
        participants.put(p.getId(), p);
    }

    // ---------- actions (all go through Command so they can be undone)
    public void register(String eventId, String participantId) {
        invoker.run(new RegisterCommand(findEvent(eventId), findParticipant(participantId)));
    }

    public void cancel(String eventId, String participantId) {
        invoker.run(new CancelCommand(findEvent(eventId), findParticipant(participantId)));
    }

    public void undoLast() { invoker.undoLast(); }

    public void closeEvent(String eventId) { findEvent(eventId).close(); }

    // ---------- queries
    public List<Event> listEvents() { return new ArrayList<>(events.values()); }

    public Event getEvent(String eventId) { return findEvent(eventId); }

    public List<String> getAuditLog() { return audit.getEntries(); }

    // ---------- helpers
    private Event findEvent(String id) {
        Event e = events.get(id);
        if (e == null) throw new IllegalArgumentException("No event with id " + id + ".");
        return e;
    }

    private Participant findParticipant(String id) {
        Participant p = participants.get(id);
        if (p == null) throw new IllegalArgumentException("No participant with id " + id + ".");
        return p;
    }
}