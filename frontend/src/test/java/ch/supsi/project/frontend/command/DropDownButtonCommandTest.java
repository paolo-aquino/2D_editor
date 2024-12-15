package ch.supsi.project.frontend.command;

import ch.supsi.project.frontend.controller.DropDrownButtonController;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class DropDownButtonCommandTest {

    @Test
    public void constructor() {
        DropDownButtonCommand command = new DropDownButtonCommand(null);
        Assertions.assertNotNull(command);
        Assertions.assertNull(command.controller);
    }

    @Test
    public void constructor1() {
        DropDrownButtonController mockController = Mockito.mock(DropDrownButtonController.class);

        DropDownButtonCommand command = new DropDownButtonCommand(mockController);
        Assertions.assertNotNull(command);
        Assertions.assertEquals(mockController, command.controller);
    }

    @Test
    public void create0() {
        InstantiationException e = Assertions.assertThrows(InstantiationException.class, () -> DropDownButtonCommand.create(null));

        Assertions.assertEquals("command controller cannot be null!", e.getMessage());
    }

    @Test
    public void create1() throws InstantiationException {
        DropDrownButtonController mockController = Mockito.mock(DropDrownButtonController.class);

        DropDownButtonCommand command = DropDownButtonCommand.create(mockController);
        Assertions.assertNotNull(command);
        Assertions.assertEquals(mockController, command.controller);
    }

    @Test
    public void execute() throws InstantiationException {
        DropDrownButtonController mockController = Mockito.mock(DropDrownButtonController.class);
        DropDownButtonCommand command = DropDownButtonCommand.create(mockController);

        command.execute();
        Mockito.verify(mockController, Mockito.times(1)).toggleVisibility();
    }
}
