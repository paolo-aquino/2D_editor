package ch.supsi.project.frontend.controller;

import ch.supsi.project.frontend.observer.ImageVisibleObserver;

import java.util.ArrayList;
import java.util.List;

public class ImageVisibleController {
    private final List<ImageVisibleObserver> observers = new ArrayList<>();
    private boolean isMessageVisible = true;
    private boolean isImageVisible = false;

    // Add an observer to the list
    public void registerObserver(ImageVisibleObserver observer) {
        observers.add(observer);
    }

    // Remove an observer from the list
    public void removeObserver(ImageVisibleObserver observer) {
        observers.remove(observer);
    }

    // Notify all observers about the image update
    public void notifyObservers() {
        for (ImageVisibleObserver observer : observers) {
            observer.updateVisible(isMessageVisible, isImageVisible);
        }
    }

    // Method to set the image and message, then notify observers
    public void setOnNewPage() {
        isMessageVisible = true;
        isImageVisible = false;
        notifyObservers();
    }

    public void setOnImageLoad(){
        isMessageVisible = false;
        isImageVisible = true;
        notifyObservers();
    }
}
