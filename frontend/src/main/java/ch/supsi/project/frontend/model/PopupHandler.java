package ch.supsi.project.frontend.model;

import ch.supsi.project.frontend.component.Popup;

public interface PopupHandler {
    void show(Popup popup);
    void close(Popup popup);
}