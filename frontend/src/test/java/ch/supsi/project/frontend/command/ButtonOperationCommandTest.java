package ch.supsi.project.frontend.command;

import ch.supsi.project.frontend.controller.ButtonOperationController;
import ch.supsi.project.frontend.dto.InstructionDTO;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class ButtonOperationCommandTest {

    @Test
    public void constructor() {
        ButtonOperationCommand command = new ButtonOperationCommand(null);
        Assertions.assertNotNull(command);
        Assertions.assertNull(command.controller);
    }

    @Test
    public void constructor1() {
        ButtonOperationController mockController = Mockito.mock(ButtonOperationController.class);

        ButtonOperationCommand command = new ButtonOperationCommand(mockController);
        Assertions.assertNotNull(command);
        Assertions.assertEquals(mockController, command.controller);
    }

    @Test
    public void create0() {
        InstantiationException e = Assertions.assertThrows(InstantiationException.class, () -> ButtonOperationCommand.create(null));

        Assertions.assertEquals("command controller cannot be null!", e.getMessage());
    }

    @Test
    public void create1() throws InstantiationException {
        ButtonOperationController mockController = Mockito.mock(ButtonOperationController.class);

        ButtonOperationCommand command = ButtonOperationCommand.create(mockController);
        Assertions.assertNotNull(command);
        Assertions.assertEquals(mockController, command.controller);
    }

    @Test
    public void execute() throws InstantiationException {
        ButtonOperationController mockController = Mockito.mock(ButtonOperationController.class);
        InstructionDTO mockInstruction = Mockito.mock(InstructionDTO.class);

        ButtonOperationCommand command = ButtonOperationCommand.create(mockController);

        command.setInstruction(mockInstruction);

        command.execute();
        Mockito.verify(mockController, Mockito.times(1)).addInstruction(mockInstruction);
    }
}
