package ch.supsi.project.frontend.observer;

public interface ImageSubject {
    void registerObserver(ImageObserver observer);
    void removeObserver(ImageObserver observer);
    void notifyObservers();
}