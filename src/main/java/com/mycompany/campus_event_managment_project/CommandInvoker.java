/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.campus_event_managment_project;

/**
 *
 * @author DELL
 */

import java.util.ArrayDeque;
import java.util.Deque;

public class CommandInvoker {
    private final Deque<Command> history = new ArrayDeque<>();

    public void run(Command c) {
        if (c == null) throw new IllegalArgumentException("command must not be null");
        c.execute();          // if this throws, nothing goes into history
        history.push(c);
    }

    public void undoLast() {
        if (history.isEmpty()) throw new IllegalStateException("Nothing to undo.");
        Command last = history.peek();
        last.undo();          // if undo fails, the command stays in history
        history.pop();
        System.out.println("Undone: " + last.getDescription());
    }

    public boolean canUndo() { return !history.isEmpty(); }
}