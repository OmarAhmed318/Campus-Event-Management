/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.campus_event_managment_project;

/**
 *
 * @author DELL
 */
public class Student extends Participant {
    
    public Student (String id , String name ,String email){
        super(id,name,email);
    }
    
    @Override
    public String getCategory(){
        return "Student";
    }
    
}
