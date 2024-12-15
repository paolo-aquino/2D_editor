package ch.supsi.project.frontend.command;

import ch.supsi.project.frontend.composite.DispatcherComponent;
import ch.supsi.project.frontend.controller.OpenFileMediator;
import ch.supsi.project.frontend.model.Image;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class OpenFileCommandTest {

    @Test
    public void constructor() {
        OpenFileCommand command = new OpenFileCommand(null);
        Assertions.assertNotNull(command);
        Assertions.assertNull(command.controller);
    }

    @Test
    public void constructor1() {
        OpenFileMediator mockController = Mockito.mock(OpenFileMediator.class);

        OpenFileCommand command = new OpenFileCommand(mockController);
        Assertions.assertNotNull(command);
        Assertions.assertEquals(mockController, command.controller);
    }

    @Test
    public void create0() {
        InstantiationException e = Assertions.assertThrows(InstantiationException.class, () -> OpenFileCommand.create(null));

        Assertions.assertEquals("command controller cannot be null!", e.getMessage());
    }

    @Test
    public void create1() throws InstantiationException {
        OpenFileMediator mockController = Mockito.mock(OpenFileMediator.class);

        OpenFileCommand command = OpenFileCommand.create(mockController);
        Assertions.assertNotNull(command);
        Assertions.assertEquals(mockController, command.controller);
    }

    @Test
    public void execute() throws InstantiationException {
        OpenFileMediator mockController = Mockito.mock(OpenFileMediator.class);
        Image mockImage = Mockito.mock(Image.class);
        DispatcherComponent mockDispatcher = Mockito.mock(DispatcherComponent.class);

        OpenFileCommand command = OpenFileCommand.create(mockController);

        command.setImage(mockImage);
        command.setProcess(mockDispatcher);

        command.execute();

        Mockito.verify(mockController, Mockito.times(1)).openFile(mockImage, mockDispatcher);
    }
}