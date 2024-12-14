package ch.supsi.project.frontend.observer;

public interface Observer<R> {
    void update(R object);
}