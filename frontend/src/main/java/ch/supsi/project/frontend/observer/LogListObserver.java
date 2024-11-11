package ch.supsi.project.frontend.observer;

import java.util.List;

public interface LogListObserver {
    void update(List<String> operations, boolean undo);
}