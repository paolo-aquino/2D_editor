package ch.supsi.project.frontend.command;

import ch.supsi.project.frontend.composite.DispatcherComponent;
import ch.supsi.project.frontend.controller.ButtonAddController;
import ch.supsi.project.frontend.model.ImageOperation;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class ButtonAddCommandTest {
    @Test
    public void constructor() {
        ButtonAddCommand command = new ButtonAddCommand(null);
        Assertions.assertNotNull(command);
        Assertions.assertNull(command.controller);
    }

    @Test
    public void constructor1() {
        ButtonAddController mockReceiver = Mockito.mock(ButtonAddController.class);

        ButtonAddCommand command = new ButtonAddCommand(mockReceiver);
        Assertions.assertNotNull(command);
        Assertions.assertEquals(mockReceiver, command.controller);
    }

    @Test
    public void create0() {
        InstantiationException e = Assertions.assertThrows(InstantiationException.class, () -> ButtonAddCommand.create(null));

        Assertions.assertEquals("command controller cannot be null!", e.getMessage());
    }

    @Test
    public void create1() throws InstantiationException {
        ButtonAddController mockReceiver = Mockito.mock(ButtonAddController.class);

        ButtonAddCommand command = ButtonAddCommand.create(mockReceiver);
        Assertions.assertNotNull(command);
        Assertions.assertEquals(mockReceiver, command.controller);
    }

    @Test
    public void controlDo1() throws InstantiationException {
        ButtonAddController mockReceiver = Mockito.mock(ButtonAddController.class);
        ImageOperation imageOperation = Mockito.mock(ImageOperation.class);
        DispatcherComponent dispatcherComponent = Mockito.mock(DispatcherComponent.class);

        ButtonAddCommand command = ButtonAddCommand.create(mockReceiver);

        command.setImageOperation(imageOperation);
        command.setProcess(dispatcherComponent);

        command.execute();
        Mockito.verify(mockReceiver, Mockito.times(1)).addImageOperation(imageOperation, dispatcherComponent);
    }
}