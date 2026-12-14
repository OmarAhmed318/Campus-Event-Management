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
    private EventState state = new OpenState();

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
        state.register(this,p);
    }

    public void cancel(Participant p) {
        if (p == null) throw new IllegalArgumentException("participant must not be null");
        state.cancel(this, p);
    }
    
    public void close() {
        if (state instanceof ClosedState) throw new IllegalStateException("Event " + id + " is already closed.");
        state = new ClosedState();
        notifyObservers(ChangeType.CLOSED, null);
    }
 
    public String getId() { return id; }
    
    public String getTitle() { return title; }
    
    public LocalDate getDate() { return date; }
    
    public int getCapacity() { return capacity; }
    
    public boolean isWaitingListAvailable() { return waitingListAvailable; }
    
    public List<Participant> getRegisteredParticipants() {
        List<Participant> result = new ArrayList<>();
        for (Registration r : registrations) result.add(r.getParticipant());
        return Collections.unmodifiableList(result);
    }

    public List<Participant> getWaitlist() { return Collections.unmodifiableList(waitlist); }

    public String getStatus() {
        return state.getName();
    }
    
    public RegistrationPolicy getPolicy() { return policy; }
    
    //For setting and getting the policies 
    public void setPolicy(RegistrationPolicy policy) {
        if (policy == null) throw new IllegalArgumentException("policy must not be null");
        this.policy = policy;
    }
    
    void setState(EventState s) { this.state = s; }
    
    void promoteFromWaitlist() {
        if (waitlist.isEmpty() || getAvailableSeats() <= 0) return;
        
        Participant next = policy.selectNext(waitlist);
        waitlist.remove(next);      
        registrations.add(new Registration(next, LocalDate.now()));
        notifyObservers(ChangeType.PROMOTED, next);
    }

    void checkNotDuplicate(Participant p) {
        if (isRegistered(p) || waitlist.contains(p))
            throw new DuplicateRegistrationException(p.getName() + " is already signed up for " + id + ".");
    }

    void addRegistration(Participant p)    { registrations.add(new Registration(p, LocalDate.now())); }
    void removeRegistration(Participant p) { registrations.removeIf(r -> r.getParticipant().equals(p)); }
    void addToWaitlist(Participant p)      { waitlist.add(p); }
    boolean removeFromWaitlist(Participant p) { return waitlist.remove(p); }

    @Override
    public String toString() {
        return String.format("%s | %s | %s | %d/%d seats | waitlist %d | %s",
                id, title, date, registrations.size(), capacity, waitlist.size(), getStatus());
    }
}
