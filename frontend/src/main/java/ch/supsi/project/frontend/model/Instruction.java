package ch.supsi.project.frontend.model;

import ch.supsi.project.frontend.dto.InstructionDTO;
import ch.supsi.project.frontend.observer.InstructionObserver;

import java.util.ArrayList;
import java.util.List;

public class Instruction extends Observable<InstructionObserver, InstructionDTO> implements InstructionHandler {
    private final List<InstructionObserver> observers = new ArrayList<>();

    @Override
    public List<InstructionObserver> getObservers() {
        return observers;
    }

    @Override
    public void setInstruction(String description, ImageOperation imageOperation) {
        setObject(new InstructionDTO(description, imageOperation));
        notifyObservers();
    }
}