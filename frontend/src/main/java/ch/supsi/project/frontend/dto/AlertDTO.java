package ch.supsi.project.frontend.dto;

import javafx.scene.control.Alert;

public record AlertDTO (Alert.AlertType type, String title, String header, String content){ }