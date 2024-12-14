package ch.supsi.project.frontend.composite;

import ch.supsi.project.frontend.model.ProcessState;

public interface ControlComponent {
    void setEnable(ProcessState state);
    void setDisable(ProcessState state);
}