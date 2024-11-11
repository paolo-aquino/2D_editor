package ch.supsi.project.frontend.controller;

import ch.supsi.project.frontend.observer.LogListObserver;

import java.util.ArrayList;
import java.util.List;

public class LogListController {
    private final List<LogListObserver> observers = new ArrayList<>();
    private List<String> operations;
    private boolean undo;

    // Add an observer to the list
    public void registerObserver(LogListObserver observer) {
        observers.add(observer);
    }

    // Remove an observer from the list
    public void removeObserver(LogListObserver observer) {
        observers.remove(observer);
    }

    public void notifyObservers() {
        for (LogListObserver observer : observers) {
            observer.update(operations, undo);
        }
    }

    public void addOperations(List<String> operations) {
        if (operations == null)
            this.operations = null;
        else
            this.operations = new ArrayList<>(operations);

        undo = false;
        notifyObservers();
    }

    public void removeLastOperation() {
        operations.remove(operations.size() - 1);
        undo = true;
        notifyObservers();
    }

    public void resetLog() {
        addOperations(null);
        operations.clear();
    }

    public boolean isListEmpty() {
        return operations == null || operations.isEmpty();
    }
}