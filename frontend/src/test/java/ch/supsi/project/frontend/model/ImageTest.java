package ch.supsi.project.frontend.model;

import ch.supsi.project.backend.images.type.ImageFile;
import ch.supsi.project.frontend.observer.ImageObserver;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class ImageTest {

    private Image image;
    private ImageObserver mockObserver;

    @BeforeEach
    public void setUp() {
        image = new Image();
        mockObserver = mock(ImageObserver.class);
    }

    @Test
    public void initialState_noObservers_noImage() {
        assertTrue(image.getObservers().isEmpty());
        assertNull(image.getImage());
    }

    @Test
    public void setImage_updatesImageAndNotifiesObservers() {
        ImageFile mockImageFile = mock(ImageFile.class);
        image.registerObserver(mockObserver);

        image.setImage(mockImageFile);

        assertEquals(mockImageFile, image.getImage());
        verify(mockObserver, times(1)).update(mockImageFile);
    }

    @Test
    public void resetImage_setsImageToNullAndNotifiesObservers() {
        ImageFile mockImageFile = mock(ImageFile.class);
        image.registerObserver(mockObserver);

        image.setImage(mockImageFile);
        assertNotNull(image.getImage());

        image.resetImage();

        assertNull(image.getImage());
        verify(mockObserver, times(1)).update(null);
    }

    @Test
    public void updateImage_notifiesObserversWithoutChangingImage() {
        ImageFile mockImageFile = mock(ImageFile.class);
        image.registerObserver(mockObserver);

        image.setImage(mockImageFile);
        reset(mockObserver); // Reset to clear any prior interactions with the mock

        image.updateImage();

        assertEquals(mockImageFile, image.getImage());
        verify(mockObserver, times(1)).update(mockImageFile);
    }

    @Test
    public void addObserver_addsObserverSuccessfully() {
        image.registerObserver(mockObserver);

        List<ImageObserver> observers = image.getObservers();
        assertTrue(observers.contains(mockObserver));
    }

    @Test
    public void removeObserver_removesObserverSuccessfully() {
        image.registerObserver(mockObserver);
        assertTrue(image.getObservers().contains(mockObserver));

        image.removeObserver(mockObserver);

        assertFalse(image.getObservers().contains(mockObserver));
    }
}