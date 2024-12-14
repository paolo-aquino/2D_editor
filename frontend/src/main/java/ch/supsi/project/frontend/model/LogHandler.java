package ch.supsi.project.frontend.model;

import java.util.List;

public interface LogHandler {
    void addOperations(List<String> operations);
    void removeLastOperation();
    void resetLog();
    boolean isListEmpty();
}
