package ch.supsi.project.frontend.model;

import ch.supsi.project.frontend.dto.LogDTO;
import ch.supsi.project.frontend.observer.LogObserver;

import java.util.ArrayList;
import java.util.List;

public class Log extends Observable<LogObserver, LogDTO> implements LogHandler {
    private final List<LogObserver> observers = new ArrayList<>();

    @Override
    public List<LogObserver> getObservers() {
        return observers;
    }

    @Override
    public void addOperations(List<String> operations) {
        if (operations == null)
            setObject(new LogDTO(null, false));
        else
            setObject(new LogDTO(new ArrayList<>(operations), false));

        notifyObservers();
    }

    @Override
    public void removeLastOperation() {
        List<String> operations = getObject().operations();

        if (operations == null || operations.isEmpty()) {
            return;
        }

        List<String> updatedOperations = new ArrayList<>(operations.subList(0, operations.size() - 1));
        setObject(new LogDTO(updatedOperations, true));
        notifyObservers();
    }



    @Override
    public void resetLog() {
        setObject(null);
        notifyObservers();
    }

    @Override
    public boolean isListEmpty() {
        return getObject() == null || getObject().operations() == null || getObject().operations().isEmpty();
    }
}