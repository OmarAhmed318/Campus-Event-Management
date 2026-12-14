package com.mycompany.campus_event_managment_project;
import java.util.List;

public interface RegistrationPolicy {
    /** Picks who gets the freed seat. waitlist is never empty when called. */
    Participant selectNext(List<Participant> waitlist);
    String getName();
}