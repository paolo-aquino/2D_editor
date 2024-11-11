package ch.supsi.project.backend.images.memento;


import ch.supsi.project.backend.images.type.ImageFile;

import java.util.Stack;

public class ImageCareTaker implements CaretakerInterface{
    private static ImageCareTaker instance;
    private Stack<ImageFile> mementoStack = new Stack<>();

    private ImageCareTaker() {
    }
    public static ImageCareTaker getInstance() {
        if (instance == null) {
            instance = new ImageCareTaker();
        }
        return instance;
    }

    public void reInitialize(){
        this.mementoStack=new Stack<>();
    }
    public void saveState(MementoImageFile image) {
        mementoStack.push(image.save());
    }
    public void undo(ImageFile image) {
        if (!mementoStack.isEmpty()) {
            ImageFile memento = mementoStack.pop();
            image.restore(memento);
        }
    }
}
