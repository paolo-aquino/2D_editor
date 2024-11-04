package ch.supsi.project.frontend.observer;

import ch.supsi.project.frontend.model.ImageOperation;

public interface HistoryListObserver {
    void update(ImageOperation imageOperation);
}
