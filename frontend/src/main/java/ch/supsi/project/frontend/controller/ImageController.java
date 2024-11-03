package ch.supsi.project.frontend.controller;

import ch.supsi.project.backend.images.type.ImageFile;
import ch.supsi.project.frontend.logic.ImageFx;
import ch.supsi.project.frontend.observer.ImageObserver;

import java.util.ArrayList;
import java.util.List;

public class ImageController {
    private final List<ImageObserver> observers = new ArrayList<>();
    private ImageFile image;

    // Add an observer to the list
    public void registerObserver(ImageObserver observer) {
        observers.add(observer);
    }

    // Remove an observer from the list
    public void removeObserver(ImageObserver observer) {
        observers.remove(observer);
    }

    // Notify all observers about the image update
    public void notifyObservers() {
        for (ImageObserver observer : observers) {
            observer.update(ImageFx.toWritableImage(image));
        }
    }

    // Method to set the image and message, then notify observers
    public void setImage(ImageFile image) {
        this.image = image;
        notifyObservers();
    }

    public ImageFile getImage() {
        return image;
    }
}