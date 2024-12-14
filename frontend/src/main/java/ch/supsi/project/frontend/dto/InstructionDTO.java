package ch.supsi.project.frontend.dto;

import ch.supsi.project.frontend.model.ImageOperation;

public record InstructionDTO(String imagePath, ImageOperation operation){}