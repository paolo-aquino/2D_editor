package ch.supsi.project.frontend.command;

import ch.supsi.project.frontend.controller.SaveAsFileMediator;
import ch.supsi.project.frontend.model.Image;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class SaveAsFileCommandTest {

    @Test
    public void constructor() {
        SaveAsFileCommand command = new SaveAsFileCommand(null);
        Assertions.assertNotNull(command);
        Assertions.assertNull(command.controller);
    }

    @Test
    public void constructor1() {
        SaveAsFileMediator mockController = Mockito.mock(SaveAsFileMediator.class);

        SaveAsFileCommand command = new SaveAsFileCommand(mockController);
        Assertions.assertNotNull(command);
        Assertions.assertEquals(mockController, command.controller);
    }

    @Test
    public void create0() {
        InstantiationException e = Assertions.assertThrows(InstantiationException.class, () -> SaveAsFileCommand.create(null));

        Assertions.assertEquals("command controller cannot be null!", e.getMessage());
    }

    @Test
    public void create1() throws InstantiationException {
        SaveAsFileMediator mockController = Mockito.mock(SaveAsFileMediator.class);

        SaveAsFileCommand command = SaveAsFileCommand.create(mockController);
        Assertions.assertNotNull(command);
        Assertions.assertEquals(mockController, command.controller);
    }

    @Test
    public void execute() throws InstantiationException {
        SaveAsFileMediator mockController = Mockito.mock(SaveAsFileMediator.class);
        Image mockImage = Mockito.mock(Image.class);

        SaveAsFileCommand command = SaveAsFileCommand.create(mockController);

        command.setImage(mockImage);
        command.execute();
        Mockito.verify(mockController, Mockito.times(1)).saveFileAs(mockImage);
    }
}