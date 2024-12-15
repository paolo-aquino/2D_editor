package ch.supsi.project.frontend.controller;

import ch.supsi.project.frontend.composite.DispatcherComponent;
import ch.supsi.project.frontend.model.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class EditUndoControllerTest {

    @Test
    public void constructor0() {
        EditUndoController controller = new EditUndoController(null);
        Assertions.assertNotNull(controller);
        Assertions.assertNull(controller.handler);
    }

    @Test
    public void constructor1() {
        UndoHandler mockHandler = Mockito.mock(UndoHandler.class);

        EditUndoController controller = new EditUndoController(mockHandler);
        Assertions.assertNotNull(controller);
        Assertions.assertEquals(mockHandler, controller.handler);
    }

    @Test
    public void create0() {
        InstantiationException exception = Assertions.assertThrows(InstantiationException.class, () -> {
            EditUndoController.create(null);
        });

        Assertions.assertEquals("controller handler cannot be null!", exception.getMessage());
    }

    @Test
    public void create1() throws InstantiationException {
        UndoHandler mockHandler = Mockito.mock(UndoHandler.class);

        EditUndoController controller = EditUndoController.create(mockHandler);
        Assertions.assertNotNull(controller);
        Assertions.assertEquals(mockHandler, controller.handler);
    }

    @Test
    public void undo_withNonEmptyLog() {
        UndoHandler mockHandler = Mockito.mock(UndoHandler.class);
        DispatcherComponent mockComponent = Mockito.mock(DispatcherComponent.class);
        Image mockImage = Mockito.mock(Image.class);
        Log mockLog = Mockito.mock(Log.class);

        EditUndoController controller = new EditUndoController(mockHandler);

        Mockito.when(mockLog.isListEmpty()).thenReturn(false);

        controller.undo(mockImage, mockLog, mockComponent);

        Mockito.verify(mockLog, Mockito.times(1)).removeLastOperation();
        Mockito.verify(mockHandler, Mockito.times(1)).undo(mockImage.getImage());
        Mockito.verify(mockImage, Mockito.times(1)).updateImage();
        Mockito.verify(mockComponent, Mockito.never()).setDisable(ProcessState.MODIFIED);
    }

    @Test
    public void undo_withEmptyLog() {
        UndoHandler mockHandler = Mockito.mock(UndoHandler.class);
        DispatcherComponent mockComponent = Mockito.mock(DispatcherComponent.class);
        Image mockImage = Mockito.mock(Image.class);
        Log mockLog = Mockito.mock(Log.class);

        EditUndoController controller = new EditUndoController(mockHandler);

        Mockito.when(mockLog.isListEmpty()).thenReturn(true);

        controller.undo(mockImage, mockLog, mockComponent);

        Mockito.verify(mockLog, Mockito.times(1)).removeLastOperation();
        Mockito.verify(mockHandler, Mockito.times(1)).undo(mockImage.getImage());
        Mockito.verify(mockImage, Mockito.times(1)).updateImage();
        Mockito.verify(mockComponent, Mockito.times(1)).setDisable(ProcessState.MODIFIED);
    }
}
