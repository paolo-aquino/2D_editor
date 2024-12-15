package ch.supsi.project.frontend.command;

import ch.supsi.project.frontend.composite.DispatcherComponent;
import ch.supsi.project.frontend.controller.RunButtonController;
import ch.supsi.project.frontend.model.Image;
import ch.supsi.project.frontend.model.Log;
import ch.supsi.project.frontend.model.Pipeline;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class RunButtonCommandTest {

    @Test
    public void constructor() {
        RunButtonCommand command = new RunButtonCommand(null);
        Assertions.assertNotNull(command);
        Assertions.assertNull(command.controller);
    }

    @Test
    public void constructor1() {
        RunButtonController mockController = Mockito.mock(RunButtonController.class);

        RunButtonCommand command = new RunButtonCommand(mockController);
        Assertions.assertNotNull(command);
        Assertions.assertEquals(mockController, command.controller);
    }

    @Test
    public void create0() {
        InstantiationException e = Assertions.assertThrows(InstantiationException.class, () -> RunButtonCommand.create(null));

        Assertions.assertEquals("command controller cannot be null!", e.getMessage());
    }

    @Test
    public void create1() throws InstantiationException {
        RunButtonController mockController = Mockito.mock(RunButtonController.class);

        RunButtonCommand command = RunButtonCommand.create(mockController);
        Assertions.assertNotNull(command);
        Assertions.assertEquals(mockController, command.controller);
    }

    @Test
    public void execute() throws InstantiationException {
        RunButtonController mockController = Mockito.mock(RunButtonController.class);
        Pipeline mockPipeline = Mockito.mock(Pipeline.class);
        Image mockImage = Mockito.mock(Image.class);
        Log mockLog = Mockito.mock(Log.class);
        DispatcherComponent mockComponentOnProgress = Mockito.mock(DispatcherComponent.class);
        DispatcherComponent mockComponentOnModified = Mockito.mock(DispatcherComponent.class);

        RunButtonCommand command = RunButtonCommand.create(mockController);

        command.setPipeline(mockPipeline);
        command.setImage(mockImage);
        command.setLog(mockLog);
        command.setComponentOnProgress(mockComponentOnProgress);
        command.setComponentOnModified(mockComponentOnModified);

        command.execute();
        Mockito.verify(mockController, Mockito.times(1))
                .runButton(mockPipeline, mockImage, mockLog, mockComponentOnProgress, mockComponentOnModified);
    }
}