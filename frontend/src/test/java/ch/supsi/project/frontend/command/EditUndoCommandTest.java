package ch.supsi.project.frontend.command;

import ch.supsi.project.frontend.controller.ImageController;
import ch.supsi.project.frontend.controller.LogListController;
import ch.supsi.project.frontend.model.ImageEditor;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class EditUndoCommandTest {

    @Test
    public void constructor0() {
        EditUndoCommand command = new EditUndoCommand(null, null, null);
        Assertions.assertNotNull(command);
        Assertions.assertNull(command.controller);
        Assertions.assertNull(command.editor);
        Assertions.assertNull(command.listController);
    }

    @Test
    public void constructor1() {
        ImageEditor mockImageEditor = Mockito.mock(ImageEditor.class);
        ImageController mockImageController = Mockito.mock(ImageController.class);
        LogListController mockLogListController = Mockito.mock(LogListController.class);

        EditUndoCommand command = new EditUndoCommand(mockImageEditor, mockImageController, mockLogListController);
        Assertions.assertNotNull(command);
        Assertions.assertEquals(mockImageEditor, command.editor);
        Assertions.assertEquals(mockImageController, command.controller);
        Assertions.assertEquals(mockLogListController, command.listController);
    }

    @Test
    public void execute() {
        ImageEditor mockImageEditor = Mockito.mock(ImageEditor.class);
        ImageController mockImageController = Mockito.mock(ImageController.class);
        LogListController mockLogListController = Mockito.mock(LogListController.class);

        EditUndoCommand command = new EditUndoCommand(mockImageEditor, mockImageController, mockLogListController);

        command.execute();
        Mockito.verify(null);

    }
}
