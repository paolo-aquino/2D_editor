package ch.supsi.project.frontend.model;

import ch.supsi.project.frontend.dto.PipelineDTO;
import ch.supsi.project.frontend.observer.PipelineObserver;

import java.util.ArrayList;
import java.util.List;

public class Pipeline extends Observable<PipelineObserver, PipelineDTO> implements PipelineHandler{
    private final List<PipelineObserver> observers = new ArrayList<>();
    private boolean visible = true;

    private final List<ImageOperation> operations = new ArrayList<>();

    @Override
    public List<PipelineObserver> getObservers() {
        return observers;
    }

    @Override
    public void setPipeline(PipelineDTO pipelineDTO) {
        setObject(pipelineDTO);

        if(pipelineDTO != null)
            operations.add(pipelineDTO.imageOperation());

        notifyObservers();
    }

    @Override
    public void clear() {
        setObject(null);
        operations.clear();
        notifyObservers();
    }

    @Override
    public void toggleVisibility() {
        this.visible = !visible;
        setObject(new PipelineDTO(null, visible));
        notifyObservers();
    }

    @Override
    public List<ImageOperation> getOperations() {
        return operations;
    }
}