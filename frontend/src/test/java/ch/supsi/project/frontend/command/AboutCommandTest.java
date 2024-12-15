package ch.supsi.project.frontend.command;

import ch.supsi.project.frontend.controller.AboutMediator;
import javafx.application.Platform;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class AboutCommandTest {
    @Test
    public void constructor() {
        AboutCommand command = new AboutCommand(null);
        Assertions.assertNotNull(command);
        Assertions.assertNull(command.mediator);
    }

    @Test
    public void constructor1() {
        AboutMediator mockReceiver = Mockito.mock(AboutMediator.class);

        AboutCommand command = new AboutCommand(mockReceiver);
        Assertions.assertNotNull(command);
        Assertions.assertEquals(mockReceiver, command.mediator);
    }

    @Test
    public void create0() {
        InstantiationException e = Assertions.assertThrows(InstantiationException.class, () -> AboutCommand.create(null));

        Assertions.assertEquals("command controller cannot be null!", e.getMessage());
    }

    @Test
    public void create1() throws InstantiationException {
        AboutMediator mockReceiver = Mockito.mock(AboutMediator.class);

        AboutCommand command = AboutCommand.create(mockReceiver);
        Assertions.assertNotNull(command);
        Assertions.assertEquals(mockReceiver, command.mediator);
    }

    @Test
    public void controlDo1() throws InstantiationException {
        AboutMediator mockReceiver = Mockito.mock(AboutMediator.class);

        AboutCommand command = AboutCommand.create(mockReceiver);
        command.execute();
        Mockito.verify(mockReceiver, Mockito.times(1)).showAbout();
    }
}