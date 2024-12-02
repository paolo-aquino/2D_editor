package ch.supsi.project.frontend.command;

import ch.supsi.project.frontend.controller.ImageController;
import ch.supsi.project.frontend.controller.InstructionController;
import ch.supsi.project.frontend.controller.LocalizationController;
import ch.supsi.project.frontend.model.FlipOperation;
import ch.supsi.project.frontend.model.ImageEditor;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class FlipButtonCommandTest {

    @Test
    public void constructor0(){
        FlipButtonCommand command = new FlipButtonCommand(null, null, null, null, null);
        Assertions.assertNotNull(command);
        Assertions.assertNull(command.localizationController);
        Assertions.assertNull(command.controller);
        Assertions.assertNull(command.flipOperation);
        Assertions.assertNull(command.editor);
        Assertions.assertNull(command.instructionController);
    }

    @Test
    public void constructor1(){
        LocalizationController mockLocalizationController = Mockito.mock(LocalizationController.class);
        ImageController mockImageController = Mockito.mock(ImageController.class);
        FlipOperation mockFlipOperation = Mockito.mock(FlipOperation.class);
        ImageEditor mockEditor = Mockito.mock(ImageEditor.class);
        InstructionController mockInstructionController = Mockito.mock(InstructionController.class);

        FlipButtonCommand command = new FlipButtonCommand(mockEditor, mockImageController, mockInstructionController, mockLocalizationController, mockFlipOperation);
        Assertions.assertNotNull(command);
        Assertions.assertEquals(mockLocalizationController, command.localizationController);
        Assertions.assertEquals(mockImageController, command.controller);
        Assertions.assertEquals(mockFlipOperation, command.flipOperation);
        Assertions.assertEquals(mockInstructionController, command.instructionController);
        Assertions.assertEquals(mockEditor, command.editor);
    }

    @Test
    public void execute() {
        InstructionController mockInstructionController = Mockito.mock(InstructionController.class);
        FlipOperation mockFlipOperation = Mockito.mock(FlipOperation.class);


    }
}
