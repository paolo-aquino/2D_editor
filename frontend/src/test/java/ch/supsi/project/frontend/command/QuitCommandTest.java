package ch.supsi.project.frontend.command;

import ch.supsi.project.frontend.controller.QuitMediator;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class QuitCommandTest {

    @Test
    public void constructor() {
        QuitCommand command = new QuitCommand(null);
        Assertions.assertNotNull(command);
        Assertions.assertNull(command.controller);
    }

    @Test
    public void constructor1() {
        QuitMediator mockController = Mockito.mock(QuitMediator.class);

        QuitCommand command = new QuitCommand(mockController);
        Assertions.assertNotNull(command);
        Assertions.assertEquals(mockController, command.controller);
    }

    @Test
    public void create0() {
        InstantiationException e = Assertions.assertThrows(InstantiationException.class, () -> QuitCommand.create(null));

        Assertions.assertEquals("command controller cannot be null!", e.getMessage());
    }

    @Test
    public void create1() throws InstantiationException {
        QuitMediator mockController = Mockito.mock(QuitMediator.class);

        QuitCommand command = QuitCommand.create(mockController);
        Assertions.assertNotNull(command);
        Assertions.assertEquals(mockController, command.controller);
    }

    @Test
    public void execute() throws InstantiationException {
        QuitMediator mockController = Mockito.mock(QuitMediator.class);
        QuitCommand command = QuitCommand.create(mockController);

        command.execute();
        Mockito.verify(mockController, Mockito.times(1)).quit();
    }
}