package ch.supsi.project.frontend.command;

import org.junit.jupiter.api.Test;

import ch.supsi.project.frontend.controller.PipelineViewController;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class DropDownButtonCommandTest {

    @Test
    public void constructor0() {
        DropDownButtonCommand command = new DropDownButtonCommand(null);
        Assertions.assertNotNull(command);
    }

    @Test
    public void execute0() {
        PipelineViewController mockController = Mockito.mock(PipelineViewController.class);

        DropDownButtonCommand command = new DropDownButtonCommand(mockController);
        command.execute();
        Mockito.verify(mockController, Mockito.times(1)).toggleVisibility();
    }

    @Test
    public void executeWithNullController() {
        DropDownButtonCommand command = new DropDownButtonCommand(null);
        Assertions.assertDoesNotThrow(() -> command.execute());
    }
}