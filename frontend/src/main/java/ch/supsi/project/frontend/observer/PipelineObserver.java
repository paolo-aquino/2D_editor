package ch.supsi.project.frontend.observer;

import ch.supsi.project.frontend.dto.PipelineDTO;

public interface PipelineObserver extends Observer<PipelineDTO> {
    @Override
    void update(PipelineDTO pipeline);
}