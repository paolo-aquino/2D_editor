package ch.supsi.project.frontend.model;

import ch.supsi.project.backend.images.type.ImageFile;
import ch.supsi.project.frontend.observer.ImageObserver;

import java.util.ArrayList;
import java.util.List;

public class Image extends Observable<ImageObserver, ImageFile> implements ImageHandler {
    private final List<ImageObserver> observers = new ArrayList<>();

    @Override
    public List<ImageObserver> getObservers() {
        return observers;
    }

    @Override
    public ImageFile getImage() {
        return getObject();
    }

    @Override
    public void setImage(ImageFile image) {
        setObject(image);
        notifyObservers();
    }

    @Override
    public void resetImage() {
        setObject(null);
        notifyObservers();
    }

    @Override
    public void updateImage() {
        notifyObservers();
    }
}