package ch.supsi.project.frontend.command;

import ch.supsi.project.frontend.composite.DispatcherComponent;
import ch.supsi.project.frontend.controller.NewFileMediator;
import ch.supsi.project.frontend.model.Image;
import ch.supsi.project.frontend.model.Log;
import ch.supsi.project.frontend.model.Pipeline;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class NewFileCommandTest {

    @Test
    public void constructor() {
        NewFileCommand command = new NewFileCommand(null);
        Assertions.assertNotNull(command);
        Assertions.assertNull(command.controller);
    }

    @Test
    public void constructor1() {
        NewFileMediator mockController = Mockito.mock(NewFileMediator.class);

        NewFileCommand command = new NewFileCommand(mockController);
        Assertions.assertNotNull(command);
        Assertions.assertEquals(mockController, command.controller);
    }

    @Test
    public void create0() {
        InstantiationException e = Assertions.assertThrows(InstantiationException.class, () -> NewFileCommand.create(null));

        Assertions.assertEquals("command controller cannot be null!", e.getMessage());
    }

    @Test
    public void create1() throws InstantiationException {
        NewFileMediator mockController = Mockito.mock(NewFileMediator.class);

        NewFileCommand command = NewFileCommand.create(mockController);
        Assertions.assertNotNull(command);
        Assertions.assertEquals(mockController, command.controller);
    }

    @Test
    public void execute() throws InstantiationException {
        // Arrange
        NewFileMediator mockController = Mockito.mock(NewFileMediator.class);
        Image mockImage = Mockito.mock(Image.class);
        Pipeline mockPipeline = Mockito.mock(Pipeline.class);
        Log mockLog = Mockito.mock(Log.class);
        DispatcherComponent mockDispatcher = Mockito.mock(DispatcherComponent.class);

        NewFileCommand command = NewFileCommand.create(mockController);

        // Set fields
        command.setImage(mockImage);
        command.setPipeline(mockPipeline);
        command.setLog(mockLog);
        command.setProcess(mockDispatcher);

        // Act
        command.execute();

        // Assert
        Mockito.verify(mockController, Mockito.times(1))
                .newPage(mockImage, mockPipeline, mockLog, mockDispatcher);
    }
}