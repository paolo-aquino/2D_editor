package ch.supsi.project.frontend.observer;

import ch.supsi.project.frontend.model.ImageOperation;

public interface PipelineListObserver {
    void update(ImageOperation imageOperation);
}