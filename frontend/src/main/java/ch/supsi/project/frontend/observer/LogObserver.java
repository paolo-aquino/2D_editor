package ch.supsi.project.frontend.observer;

import ch.supsi.project.frontend.dto.LogDTO;

public interface LogObserver extends Observer<LogDTO> {
    @Override
    void update(LogDTO log);
}