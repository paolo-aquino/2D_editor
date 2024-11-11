package ch.supsi.project.frontend.controller;

import ch.supsi.project.frontend.observer.PipelineVisibilityObserver;

import java.util.ArrayList;
import java.util.List;

public class PipelineViewController {
    private final List<PipelineVisibilityObserver> observers = new ArrayList<>();
    private boolean visible = false;

    public void registerObserver(PipelineVisibilityObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(PipelineVisibilityObserver observer) {
        observers.remove(observer);
    }

    public void notifyObservers() {
        for (PipelineVisibilityObserver observer : observers) {
            observer.updateVisibility(visible);
        }
    }

    public void toggleVisibility() {
        this.visible = !visible;
        notifyObservers();
    }
}