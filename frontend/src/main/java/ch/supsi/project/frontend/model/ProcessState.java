package ch.supsi.project.frontend.model;

public enum ProcessState {
    NOT_STARTED, // Initial state
    LOADED,      // Data or resources loaded
    IN_PROGRESS, // Work or operations added/ongoing
    MODIFIED,     // Final state where changes have occurred
}