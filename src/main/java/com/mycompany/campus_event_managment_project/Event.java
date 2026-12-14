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
    private List<Registration> registrations = new ArrayList<>();
    private List<Participant> waitlist = new ArrayList<>();
    private RegistrationPolicy policy = new FirstComeFirstServedPolicy();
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
        if (date == null) throw new IllegalArgumentException("date must not be null");
        this.id = id;
        this.title = title;
        this.capacity = capacity;
        this.date = date;
        this.waitingListAvailable = waitingListAvailable;
    }
    
    @Override
    public void registerObserver(EventObserver o) {
        if (observers.contains(o))
            throw new IllegalStateException("observer is already attached to event " + id);
        observers.add(o);
    }
    
    @Override
    public void removeObserver(EventObserver o) {
        if (!observers.remove(o))
            throw new IllegalStateException("observer is not attached to event " + id);
    }
    
    @Override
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
    
    public boolean isRegistered(Participant p) {
    for (Registration r : registrations)
        if (r.getParticipant().equals(p)) return true;
    return false;
}

    public int getAvailableSeats() { return capacity - registrations.size(); }
    
    public void register(Participant p) {
        
        if (p == null) throw new IllegalArgumentException("participant must not be null");
        
        if (isRegistered(p) || waitlist.contains(p))
            throw new DuplicateRegistrationException(p.getName() + " is already signed up for " + id + ".");

        if (getAvailableSeats() > 0) {
            registrations.add(new Registration(p, LocalDate.now()));
            notifyObservers(ChangeType.REGISTERED, p);
            if (getAvailableSeats() == 0) notifyObservers(ChangeType.FULL, null);
        } else if (waitingListAvailable) {
            waitlist.add(p);
            notifyObservers(ChangeType.WAITLISTED, p);
        } else {
            throw new EventFullException("Event " + id + " is full and has no waiting list.");
        }
    }

    public void cancel(Participant p) {
        if (p == null) throw new IllegalArgumentException("participant must not be null");
        if (isRegistered(p)) {
            registrations.removeIf(r -> r.getParticipant().equals(p));
            notifyObservers(ChangeType.CANCELLED, p);
            promoteFromWaitlist();
        } else if (waitlist.remove(p)) {
            notifyObservers(ChangeType.CANCELLED, p);
        } else {
            throw new InvalidCancellationException(p.getName() + " is not signed up for " + id + ".");
        }
    }

    private void promoteFromWaitlist() {
        if (waitlist.isEmpty() || getAvailableSeats() <= 0) return;
        
        Participant next = policy.selectNext(waitlist);
        waitlist.remove(next);      
        registrations.add(new Registration(next, LocalDate.now()));
        notifyObservers(ChangeType.PROMOTED, next);
        
        if (getAvailableSeats() == 0) notifyObservers(ChangeType.FULL, null);
    }
 
    public String getId() { return id; }
    
    public String getTitle() { return title; }
    
    public LocalDate getDate() { return date; }
    
    public int getCapacity() { return capacity; }
    
    public boolean isWaitingListAvailable() { return waitingListAvailable; }

    public String getStatus() {
        if (closed) return "CLOSED";
        return getAvailableSeats() == 0 ? "FULL" : "OPEN";
    }

    public List<Participant> getRegisteredParticipants() {
        List<Participant> result = new ArrayList<>();
        for (Registration r : registrations) result.add(r.getParticipant());
        return Collections.unmodifiableList(result);
    }

    public List<Participant> getWaitlist() { return Collections.unmodifiableList(waitlist); }
    
    @Override
    public String toString() {
        return String.format("%s | %s | %s | %d/%d seats | waitlist %d | %s",
                id, title, date, registrations.size(), capacity, waitlist.size(), getStatus());
    }
    
    
    //For setting and getting the policies 
    public void setPolicy(RegistrationPolicy policy) {
        if (policy == null) throw new IllegalArgumentException("policy must not be null");
        this.policy = policy;
    }

    public RegistrationPolicy getPolicy() { return policy; }

}
