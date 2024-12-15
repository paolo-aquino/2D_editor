package ch.supsi.project.frontend.controller;

import ch.supsi.project.frontend.composite.DispatcherComponent;
import ch.supsi.project.frontend.dto.PipelineDTO;
import ch.supsi.project.frontend.model.ImageOperation;
import ch.supsi.project.frontend.model.PipelineHandler;
import ch.supsi.project.frontend.model.ProcessState;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;

import java.util.Collections;
import java.util.List;

public class ButtonAddControllerTest {

    @Test
    public void constructor0() {
        ButtonAddController controller = new ButtonAddController(null);
        Assertions.assertNotNull(controller);
        Assertions.assertNull(controller.handler);
    }

    @Test
    public void constructor1() {
        PipelineHandler mockHandler = Mockito.mock(PipelineHandler.class);

        ButtonAddController controller = new ButtonAddController(mockHandler);
        Assertions.assertNotNull(controller);
        Assertions.assertEquals(mockHandler, controller.handler);
    }

    @Test
    public void create0() {
        InstantiationException exception = Assertions.assertThrows(InstantiationException.class, () -> {
            ButtonAddController.create(null);
        });

        Assertions.assertEquals("controller handler cannot be null!", exception.getMessage());
    }

    @Test
    public void create1() throws InstantiationException {
        PipelineHandler mockHandler = Mockito.mock(PipelineHandler.class);

        ButtonAddController controller = ButtonAddController.create(mockHandler);
        Assertions.assertNotNull(controller);
        Assertions.assertEquals(mockHandler, controller.handler);
    }

    @Test
    public void addImageOperation_nonEmptyOperations() {
        PipelineHandler mockHandler = Mockito.mock(PipelineHandler.class);
        DispatcherComponent mockDispatcher = Mockito.mock(DispatcherComponent.class);
        ImageOperation mockImageOperation = Mockito.mock(ImageOperation.class);

        ButtonAddController controller = new ButtonAddController(mockHandler);

        List<ImageOperation> mockOperations = List.of(Mockito.mock(ImageOperation.class));
        Mockito.when(mockHandler.getOperations()).thenReturn(mockOperations);

        controller.addImageOperation(mockImageOperation, mockDispatcher);

        ArgumentCaptor<PipelineDTO> pipelineCaptor = ArgumentCaptor.forClass(PipelineDTO.class);
        Mockito.verify(mockHandler).setPipeline(pipelineCaptor.capture());
        Mockito.verify(mockDispatcher).setEnable(ProcessState.IN_PROGRESS);

        PipelineDTO capturedPipeline = pipelineCaptor.getValue();
        Assertions.assertEquals(mockImageOperation, capturedPipeline.imageOperation());
        Assertions.assertTrue(capturedPipeline.visible());
    }

    @Test
    public void addImageOperation_emptyOperations() {
        PipelineHandler mockHandler = Mockito.mock(PipelineHandler.class);
        DispatcherComponent mockDispatcher = Mockito.mock(DispatcherComponent.class);
        ImageOperation mockImageOperation = Mockito.mock(ImageOperation.class);

        ButtonAddController controller = new ButtonAddController(mockHandler);

        Mockito.when(mockHandler.getOperations()).thenReturn(Collections.emptyList());

        controller.addImageOperation(mockImageOperation, mockDispatcher);

        ArgumentCaptor<PipelineDTO> pipelineCaptor = ArgumentCaptor.forClass(PipelineDTO.class);
        Mockito.verify(mockHandler).setPipeline(pipelineCaptor.capture());
        Mockito.verify(mockDispatcher, Mockito.never()).setEnable(ProcessState.IN_PROGRESS);

        PipelineDTO capturedPipeline = pipelineCaptor.getValue();
        Assertions.assertEquals(mockImageOperation, capturedPipeline.imageOperation());
        Assertions.assertTrue(capturedPipeline.visible());
    }
}