package ch.supsi.project.frontend.controller;

import ch.supsi.project.frontend.composite.DispatcherComponent;
import ch.supsi.project.frontend.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.testfx.framework.junit5.ApplicationExtension;
import java.nio.file.Path;


import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(ApplicationExtension.class)
public class OpenFileMediatorTest {

    private ImageEditor mockHandler;
    private Image mockImage;
    private DispatcherComponent mockDispatcher;
    private LocalizationController mockLocalizationController;
    private Path mockPath;

    @BeforeEach
    public void setUp() {
        mockHandler = mock(ImageEditor.class);
        mockImage = mock(Image.class);
        mockDispatcher = mock(DispatcherComponent.class);
        mockLocalizationController = mock(LocalizationController.class);
        mockPath = mock(Path.class);
    }

    @Test
    public void constructorWithNullHandler() {
        OpenFileMediator mediator = new OpenFileMediator(null);
        assertNotNull(mediator);
        assertNull(mediator.handler);
    }

    @Test
    public void constructorWithHandler() {
        OpenFileMediator mediator = new OpenFileMediator(mockHandler);
        assertNotNull(mediator);
        assertEquals(mockHandler, mediator.handler);
    }

    @Test
    public void factoryMethodWithNullHandler() {
        InstantiationException exception = assertThrows(
                InstantiationException.class,
                () -> OpenFileMediator.create(null)
        );
        assertEquals("controller handler cannot be null!", exception.getMessage());
    }

    @Test
    public void factoryMethodWithValidHandler() throws InstantiationException {
        OpenFileMediator mediator = OpenFileMediator.create(mockHandler);
        assertNotNull(mediator);
        assertEquals(mockHandler, mediator.handler);
    }

}