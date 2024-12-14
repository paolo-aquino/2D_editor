package ch.supsi.project.frontend.dto;

import java.util.List;

public record LogDTO(List<String> operations, boolean undo) {}