package ch.supsi.project.frontend.model;

import ch.supsi.project.frontend.observer.Observer;
import java.util.List;

public abstract class Observable<T extends Observer<R>, R> implements ObservableHandler<T> {
    private R object;

    protected R getObject() {
        return object;
    }

    protected void setObject(R object) {
        this.object = object;
    }

    protected abstract List<T> getObservers();

    protected void notifyObservers() {
        for (T observer : getObservers()) {
            observer.update(object);
        }
    }

    @Override
    public void registerObserver(T observer) {
        getObservers().add(observer);
    }

    @Override
    public void removeObserver(T observer) {
        getObservers().remove(observer);
    }
}