/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.campus_event_managment_project;

/**
 *
 * @author DELL
 */
import java.util.Objects;

public abstract class Participant {
    private final String id ;
    private final String name;
    private final String email;
    
    protected Participant (String id , String name ,String email ){
        
        if (id == null || id.isBlank()) throw new IllegalArgumentException("id must not be empty");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("name must not be empty");
        if (email == null || email.isBlank()) throw new IllegalArgumentException("email must not be empty");
        this.id = id ;
        this.name = name ;
        this.email= email ;
    }
    
    public String getId(){
        return id ;
    }
    
    public String getName(){
        return name;
    }
    
    public String getEmail(){
        return email ;
    }
    
    public abstract String getCategory();

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Participant)) return false;
        return id.equals(((Participant) o).id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

}
