package ch.supsi.project.frontend.model;

import ch.supsi.project.frontend.observer.Observer;

public interface ObservableHandler<T extends Observer<?>> {
    void registerObserver(T observer);
    void removeObserver(T observer);
}