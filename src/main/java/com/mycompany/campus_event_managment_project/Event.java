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
import java.util.ArrayList;
import java.time.LocalDate;
import java.util.Collections;

public class Event implements Subject {
    private List<EventObserver> observers = new ArrayList<>();
    private List<Registeration> registerations = new ArrayList<>();
    private List<Participant> waitlist = new ArrayList<>();
    
    private String id;
    private String title;
    private int capacity;
    private LocalDate date;
    private boolean waitingListAvailable;
    
    private boolean closed;  //temporary

    public Event(String id, String title, int capacity, LocalDate date, boolean waitingListAvailable) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("id must not be empty");
        if (title == null || title.isBlank()) throw new IllegalArgumentException("title must not be empty");
        if (capacity <= 0) throw new IllegalArgumentException("capacity must be positive, got " + capacity);
        this.id = id;
        this.title = title;
        this.capacity = capacity;
        this.date = date;
        this.waitingListAvailable = waitingListAvailable;
    }
    
    public void registerObserver(EventObserver o) {
        if (observers.contains(o))
            throw new IllegalStateException("observer is already attached to event " + id);
        observers.add(o);
    }
    
    public void removeObserver(EventObserver o) {
        if (!observers.remove(o))
            throw new IllegalStateException("observer is not attached to event " + id);
    }
    
    public void notifyObservers(ChangeType t, Participant p) {
        for(EventObserver o : new ArrayList<>(observers)) {
            try {
                o.update(this, t, p);
            } catch (RuntimeException ex) {                    // one bad observer can't block the others
                System.err.println("Observer " + o.getClass().getSimpleName()
                        + " failed on " + t + " for event " + id + ": " + ex.getMessage());
            }
        }
    }
    
    public String getId() { return id; }
    public String getTitle() { return title; }
    public LocalDate getDate() { return date; }
    public int getCapacity() { return capacity; }
    public boolean isWaitingListAvailable() { return waitingListAvailable; }
    public int getAvailableSeats() { return capacity - registerations.size(); }

    public String getStatus() {
        if (closed) return "CLOSED";
        return getAvailableSeats() == 0 ? "FULL" : "OPEN";
    }

    public List<Participant> getRegisteredParticipants() {
        List<Participant> result = new ArrayList<>();
        for (Registeration r : registerations) result.add(r.getParticipant());
        return Collections.unmodifiableList(result);
    }

    public List<Participant> getWaitlist() { return Collections.unmodifiableList(waitlist); }
    
    @Override
    public String toString() {
        return String.format("%s | %s | %s | %d/%d seats | waitlist %d | %s",
                id, title, date, registerations.size(), capacity, waitlist.size(), getStatus());
    }
}
