package ch.supsi.project.frontend.command;

import ch.supsi.project.frontend.composite.DispatcherComponent;
import ch.supsi.project.frontend.controller.SaveFileMediator;
import ch.supsi.project.frontend.model.Image;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class SaveFileCommandTest {

    @Test
    public void constructor() {
        SaveFileCommand command = new SaveFileCommand(null);
        Assertions.assertNotNull(command);
        Assertions.assertNull(command.controller);
    }

    @Test
    public void constructor1() {
        SaveFileMediator mockController = Mockito.mock(SaveFileMediator.class);

        SaveFileCommand command = new SaveFileCommand(mockController);
        Assertions.assertNotNull(command);
        Assertions.assertEquals(mockController, command.controller);
    }

    @Test
    public void create0() {
        InstantiationException e = Assertions.assertThrows(InstantiationException.class, () -> SaveFileCommand.create(null));

        Assertions.assertEquals("command controller cannot be null!", e.getMessage());
    }

    @Test
    public void create1() throws InstantiationException {
        SaveFileMediator mockController = Mockito.mock(SaveFileMediator.class);

        SaveFileCommand command = SaveFileCommand.create(mockController);
        Assertions.assertNotNull(command);
        Assertions.assertEquals(mockController, command.controller);
    }

    @Test
    public void execute() throws InstantiationException {
        SaveFileMediator mockController = Mockito.mock(SaveFileMediator.class);
        Image mockImage = Mockito.mock(Image.class);
        DispatcherComponent mockComponent = Mockito.mock(DispatcherComponent.class);

        SaveFileCommand command = SaveFileCommand.create(mockController);

        command.setImage(mockImage);
        command.setComponent(mockComponent);

        command.execute();
        Mockito.verify(mockController, Mockito.times(1)).saveFile(mockImage, mockComponent);
    }
}