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
import java.util.Collections;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class AuditLogger implements EventObserver {
    private final List<String> entries = new ArrayList<>();
    private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    
    @Override
    public void update(Event e, ChangeType t, Participant p) {
        String who = (p == null) ? "-" : p.getId() + " (" + p.getCategory() + ")";
        entries.add(String.format("%s | %-10s | event=%s | participant=%s | seats left=%d",
                LocalDateTime.now().format(TIME_FORMAT), t, e.getId(), who, e.getAvailableSeats()));
    }
    
    public List<String> getEntries() {
        return Collections.unmodifiableList(entries);
    }
}
