package ch.supsi.project.frontend.controller;

import ch.supsi.project.frontend.composite.DispatcherComponent;
import ch.supsi.project.frontend.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class RunButtonControllerTest {

    private ImageEditor mockHandler;
    private Pipeline mockPipeline;
    private Image mockImage;
    private Log mockLog;
    private DispatcherComponent mockComponentInProgress;
    private DispatcherComponent mockComponentOnModified;

    @BeforeEach
    public void setUp() {
        mockHandler = mock(ImageEditor.class);
        mockPipeline = mock(Pipeline.class);
        mockImage = mock(Image.class);
        mockLog = mock(Log.class);
        mockComponentInProgress = mock(DispatcherComponent.class);
        mockComponentOnModified = mock(DispatcherComponent.class);
    }

    @Test
    public void constructorWithNullHandler() {
        RunButtonController controller = new RunButtonController(null);
        assertNotNull(controller);
        assertNull(controller.handler);
    }

    @Test
    public void constructorWithValidHandler() {
        RunButtonController controller = new RunButtonController(mockHandler);
        assertNotNull(controller);
        assertEquals(mockHandler, controller.handler);
    }

    @Test
    public void factoryMethodWithNullHandler() {
        InstantiationException exception = assertThrows(
                InstantiationException.class,
                () -> RunButtonController.create(null)
        );
        assertEquals("controller handler cannot be null!", exception.getMessage());
    }

    @Test
    public void factoryMethodWithValidHandler() throws InstantiationException {
        RunButtonController controller = RunButtonController.create(mockHandler);
        assertNotNull(controller);
        assertEquals(mockHandler, controller.handler);
    }

    @Test
    public void runButton_executesPipelineAndLogsOperations() {
        RunButtonController controller = new RunButtonController(mockHandler);

        ImageOperation mockOperation1 = mock(ImageOperation.class);
        ImageOperation mockOperation2 = mock(ImageOperation.class);

        when(mockPipeline.getOperations()).thenReturn(List.of(mockOperation1, mockOperation2));

        when(mockOperation1.getLogName()).thenReturn("Operation1");
        when(mockOperation2.getLogName()).thenReturn("Operation2");

        controller.runButton(mockPipeline, mockImage, mockLog, mockComponentInProgress, mockComponentOnModified);

        verify(mockHandler).setInProgress(true);

        verify(mockOperation1).execute(any());
        verify(mockOperation2).execute(any());
        verify(mockImage, times(2)).updateImage(); // Once for each operation

        verify(mockLog).addOperations(List.of("Operation1", "Operation2"));
        verify(mockPipeline).clear();

        verify(mockComponentInProgress).setDisable(ProcessState.IN_PROGRESS);
        verify(mockComponentOnModified).setEnable(ProcessState.MODIFIED);
    }


    @Test
    public void runButton_handlesEmptyPipeline() {
        RunButtonController controller = new RunButtonController(mockHandler);

        when(mockPipeline.getOperations()).thenReturn(List.of()); // Empty pipeline
        controller.runButton(mockPipeline, mockImage, mockLog, mockComponentInProgress, mockComponentOnModified);
        verify(mockHandler).setInProgress(true);
        verify(mockImage, never()).updateImage();
        verify(mockLog).addOperations(List.of());
        verify(mockPipeline).clear();
        verify(mockComponentInProgress).setDisable(ProcessState.IN_PROGRESS);
        verify(mockComponentOnModified).setEnable(ProcessState.MODIFIED);
    }
}
