package ch.supsi.project.frontend.command;

import ch.supsi.project.frontend.composite.DispatcherComponent;
import ch.supsi.project.frontend.controller.EditUndoController;
import ch.supsi.project.frontend.model.Image;
import ch.supsi.project.frontend.model.Log;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class EditUndoCommandTest {

    @Test
    public void constructor() {
        EditUndoCommand command = new EditUndoCommand(null);
        Assertions.assertNotNull(command);
        Assertions.assertNull(command.controller);
    }

    @Test
    public void constructor1() {
        EditUndoController mockController = Mockito.mock(EditUndoController.class);

        EditUndoCommand command = new EditUndoCommand(mockController);
        Assertions.assertNotNull(command);
        Assertions.assertEquals(mockController, command.controller);
    }

    @Test
    public void create0() {
        InstantiationException e = Assertions.assertThrows(InstantiationException.class, () -> EditUndoCommand.create(null));

        Assertions.assertEquals("command controller cannot be null!", e.getMessage());
    }

    @Test
    public void create1() throws InstantiationException {
        EditUndoController mockController = Mockito.mock(EditUndoController.class);

        EditUndoCommand command = EditUndoCommand.create(mockController);
        Assertions.assertNotNull(command);
        Assertions.assertEquals(mockController, command.controller);
    }

    @Test
    public void execute() throws InstantiationException {
        // Arrange
        EditUndoController mockController = Mockito.mock(EditUndoController.class);
        Image mockImage = Mockito.mock(Image.class);
        Log mockLog = Mockito.mock(Log.class);
        DispatcherComponent mockComponent = Mockito.mock(DispatcherComponent.class);

        EditUndoCommand command = EditUndoCommand.create(mockController);

        // Set fields
        command.setImage(mockImage);
        command.setLog(mockLog);
        command.setComponent(mockComponent);

        // Act
        command.execute();

        // Assert
        Mockito.verify(mockController, Mockito.times(1)).undo(mockImage, mockLog, mockComponent);
    }
}
