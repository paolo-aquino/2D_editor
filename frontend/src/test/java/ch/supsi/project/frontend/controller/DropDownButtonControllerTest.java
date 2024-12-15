package ch.supsi.project.frontend.controller;

import ch.supsi.project.frontend.model.PipelineHandler;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class DropDownButtonControllerTest {

    @Test
    public void constructor0() {
        DropDrownButtonController controller = new DropDrownButtonController(null);
        Assertions.assertNotNull(controller);
        Assertions.assertNull(controller.handler);
    }

    @Test
    public void constructor1() {
        PipelineHandler mockHandler = Mockito.mock(PipelineHandler.class);

        DropDrownButtonController controller = new DropDrownButtonController(mockHandler);
        Assertions.assertNotNull(controller);
        Assertions.assertEquals(mockHandler, controller.handler);
    }

    @Test
    public void create0() {
        InstantiationException exception = Assertions.assertThrows(InstantiationException.class, () -> {
            DropDrownButtonController.create(null);
        });

        Assertions.assertEquals("controller handler cannot be null!", exception.getMessage());
    }

    @Test
    public void create1() throws InstantiationException {
        PipelineHandler mockHandler = Mockito.mock(PipelineHandler.class);

        DropDrownButtonController controller = DropDrownButtonController.create(mockHandler);
        Assertions.assertNotNull(controller);
        Assertions.assertEquals(mockHandler, controller.handler);
    }

    @Test
    public void toggleVisibility() {
        PipelineHandler mockHandler = Mockito.mock(PipelineHandler.class);
        DropDrownButtonController controller = new DropDrownButtonController(mockHandler);

        controller.toggleVisibility();
        Mockito.verify(mockHandler, Mockito.times(1)).toggleVisibility();
    }
}