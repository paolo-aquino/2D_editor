package ch.supsi.project.backend.images.memento;


import ch.supsi.project.backend.images.edit.VisitorFlip;
import ch.supsi.project.backend.images.type.ImageFile;

import java.util.HashSet;
import java.util.Stack;

public class Caretaker {
    private static Caretaker instance;

    private Caretaker() {
    }
    public static Caretaker getInstance() {
        if (instance == null) {
            instance = new Caretaker();
        }
        return instance;
    }

    public static void reInitialize(){
        instance.mementoStack=new Stack<>();
    }
    private Stack<ImageFile> mementoStack = new Stack<>();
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
