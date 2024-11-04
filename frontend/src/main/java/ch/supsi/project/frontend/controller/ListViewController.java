package ch.supsi.project.frontend.controller;

import ch.supsi.project.frontend.model.ImageOperation;
import ch.supsi.project.frontend.observer.HistoryListObserver;

import java.util.ArrayList;
import java.util.List;

public class ListViewController {
    private final List<HistoryListObserver> observers = new ArrayList<>();
    private ImageOperation imageOperation;

    private final List<ImageOperation> operations = new ArrayList<>();

    // Add an observer to the list
    public void registerObserver(HistoryListObserver observer) {
        observers.add(observer);
    }

    // Remove an observer from the list
    public void removeObserver(HistoryListObserver observer) {
        observers.remove(observer);
    }

    // Notify all observers about the image update
    public void notifyObservers() {
        for (HistoryListObserver observer : observers) {
            observer.update(imageOperation);
        }
    }

    // Method to set the image and message, then notify observers
    public void addImageOperation(ImageOperation imageOperation) {
        this.imageOperation = imageOperation;
        operations.add(imageOperation);
        notifyObservers();
    }

    public void resetImageOperation() {
        addImageOperation(null);
        operations.clear();
    }

    public List<ImageOperation> getOperations() {
        return operations;
    }
}