package ch.supsi.project.frontend.observer;

import ch.supsi.project.frontend.dto.InstructionDTO;
import ch.supsi.project.frontend.model.ImageOperation;
import ch.supsi.project.frontend.model.Instruction;
import javafx.scene.image.WritableImage;

public interface InstructionObserver extends Observer<InstructionDTO> {
    @Override
    void update(InstructionDTO instruction);
}