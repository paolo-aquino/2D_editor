package ch.supsi.project.frontend.command;

import ch.supsi.project.frontend.controller.HelpMediator;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class HelpCommandTest {

    @Test
    public void constructor() {
        HelpCommand command = new HelpCommand(null);
        Assertions.assertNotNull(command);
        Assertions.assertNull(command.mediator);
    }

    @Test
    public void constructor1() {
        HelpMediator mockMediator = Mockito.mock(HelpMediator.class);

        HelpCommand command = new HelpCommand(mockMediator);
        Assertions.assertNotNull(command);
        Assertions.assertEquals(mockMediator, command.mediator);
    }

    @Test
    public void create0() {
        InstantiationException e = Assertions.assertThrows(InstantiationException.class, () -> HelpCommand.create(null));

        Assertions.assertEquals("command controller cannot be null!", e.getMessage());
    }

    @Test
    public void create1() throws InstantiationException {
        HelpMediator mockMediator = Mockito.mock(HelpMediator.class);

        HelpCommand command = HelpCommand.create(mockMediator);
        Assertions.assertNotNull(command);
        Assertions.assertEquals(mockMediator, command.mediator);
    }

    @Test
    public void execute() throws InstantiationException {
        HelpMediator mockMediator = Mockito.mock(HelpMediator.class);
        HelpCommand command = HelpCommand.create(mockMediator);

        command.execute();
        Mockito.verify(mockMediator, Mockito.times(1)).showHelp();
    }
}