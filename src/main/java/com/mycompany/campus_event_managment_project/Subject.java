/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.campus_event_managment_project;

/**
 *
 * @author DELL
 */
public interface Subject {
    public void registerObserver(EventObserver o);
    public void removeObserver(EventObserver o);
    public void notifyObservers(ChangeType t, Participant p);
}
