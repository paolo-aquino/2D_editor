package ch.supsi.project.frontend.model;

import ch.supsi.project.frontend.composite.DispatcherComponent;
import ch.supsi.project.frontend.dto.PipelineDTO;

import java.util.List;

public interface PipelineHandler {
    void setPipeline(PipelineDTO pipelineDTO);
    void clear();
    void toggleVisibility();
    List<ImageOperation> getOperations();
}