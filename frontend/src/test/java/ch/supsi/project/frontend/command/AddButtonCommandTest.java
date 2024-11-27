package ch.supsi.project.frontend.command;

import ch.supsi.project.frontend.controller.PipelineListController;
import ch.supsi.project.frontend.model.ImageOperation;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class AddButtonCommandTest {

    @Test
    public void constructor0() {
        AddButtonCommand command = new AddButtonCommand(null);
        Assertions.assertNotNull(command);
        Assertions.assertNull(command.pipelineListController);
    }

    @Test
    public void constructor1() {
        PipelineListController mockController = Mockito.mock(PipelineListController.class);
        AddButtonCommand command = new AddButtonCommand(mockController);
        Assertions.assertNotNull(command);
        Assertions.assertEquals(mockController, command.pipelineListController);
    }

    @Test
    public void execute() {
        PipelineListController mockController = Mockito.mock(PipelineListController.class);
        ImageOperation mockImageOperation = Mockito.mock(ImageOperation.class);

        AddButtonCommand command = new AddButtonCommand(mockController);
        command.setImageOperation(mockImageOperation);

        command.execute();
        Mockito.verify(mockController, Mockito.times(1)).addImageOperation(mockImageOperation);
    }

}