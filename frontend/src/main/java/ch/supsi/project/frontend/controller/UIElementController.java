package ch.supsi.project.frontend.controller;

import ch.supsi.project.frontend.model.EditorStatus;
import ch.supsi.project.frontend.observer.UIElementObserver;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UIElementController {
    private final Map<EditorStatus, List<UIElementObserver>> observersMap = new HashMap<>();

    public void registerObserver(EditorStatus key, UIElementObserver observer) {
        observersMap.computeIfAbsent(key, k -> new ArrayList<>()).add(observer);
    }

    public void setAllDisable() {
        observersMap.values().forEach(observers -> observers.forEach(observer -> observer.updateDisable(true)));
    }

    public void setEnable(EditorStatus key) {
        observersMap.get(key).forEach(observer -> observer.updateDisable(false));
    }

    public void setDisable(EditorStatus key) {
        observersMap.get(key).forEach(observer -> observer.updateDisable(true));
    }
}