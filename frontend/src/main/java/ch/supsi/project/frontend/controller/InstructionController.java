package ch.supsi.project.frontend.controller;

import ch.supsi.project.frontend.model.ImageOperation;
import ch.supsi.project.frontend.observer.InstructionObserver;

import java.util.ArrayList;
import java.util.List;

public class InstructionController {
    private final List<InstructionObserver> observers = new ArrayList<>();
    private String description;
    private String imagePath;
    private ImageOperation imageOperation;


    // Add an observer to the list
    public void registerObserver(InstructionObserver observer) {
        observers.add(observer);
    }

    // Remove an observer from the list
    public void removeObserver(InstructionObserver observer) {
        observers.remove(observer);
    }

    // Notify all observers about the image update
    public void notifyObservers() {
        for (InstructionObserver observer : observers) {
            observer.update(description, imagePath, imageOperation);
        }
    }

    // Method to set the image and message, then notify observers
    public void setInstruction(String description, String imagePath, ImageOperation imageOperation) {
        this.description = description;
        this.imagePath = imagePath;
        this.imageOperation = imageOperation;
        notifyObservers();
    }
}