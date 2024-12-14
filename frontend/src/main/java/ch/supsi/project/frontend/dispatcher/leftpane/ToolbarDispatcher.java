package ch.supsi.project.frontend.dispatcher.leftpane;

import ch.supsi.project.backend.images.type.ImageFile;
import ch.supsi.project.frontend.command.ButtonOperationCommand;
import ch.supsi.project.frontend.dto.InstructionDTO;
import ch.supsi.project.frontend.controller.LocalizationController;
import ch.supsi.project.frontend.dispatcher.AbstractDispatcher;
import ch.supsi.project.frontend.model.*;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;

import java.net.URL;
import java.util.List;
import java.util.Objects;
import java.util.ResourceBundle;

public class ToolbarDispatcher extends AbstractDispatcher {

    private final ButtonOperationCommand flipHorizontalCommand;
    private final ButtonOperationCommand flipVerticalCommand;
    private final ButtonOperationCommand negativeButtonCommand;
    private final ButtonOperationCommand rotateLeftCommand;
    private final ButtonOperationCommand rotateRightCommand;

    private final LocalizationController localizationController;
    private List<Button> buttons;

    @FXML private Button flipButtonH;
    @FXML private Button flipButtonV;
    @FXML private Button negativeButton;
    @FXML private Button rotateButtonL;
    @FXML private Button rotateButtonR;

    public ToolbarDispatcher(final ButtonOperationCommand flipHorizontalCommand, final ButtonOperationCommand flipVerticalCommand, final ButtonOperationCommand negativeButtonCommand, final ButtonOperationCommand rotateLeftCommand, final ButtonOperationCommand rotateRightCommand, final LocalizationController localizationController, EditHandler editHandler) throws InstantiationException {
        String supsiFlipH = Objects.requireNonNull(getClass().getResource("/assets/images/instructionBar/supsiFlipH.png")).toExternalForm();
        String supsiFlipV = Objects.requireNonNull(getClass().getResource("/assets/images/instructionBar/supsiFlipV.png")).toExternalForm();
        String supsiNegative = Objects.requireNonNull(getClass().getResource("/assets/images/instructionBar/supsiNegative.png")).toExternalForm();
        String supsiRotateL = Objects.requireNonNull(getClass().getResource("/assets/images/instructionBar/supsiRotateL.png")).toExternalForm();
        String supsiRotateR = Objects.requireNonNull(getClass().getResource("/assets/images/instructionBar/supsiRotateR.png")).toExternalForm();

        this.flipHorizontalCommand = flipHorizontalCommand;
        flipHorizontalCommand.setInstruction(new InstructionDTO(supsiFlipH, new ImageOperation(localizationController.localize("ui.toolbar.tooltip.flipH"), localizationController.localize("ui.instruction.flipH"), localizationController.localize("ui.log.flipH")) {
            @Override
            public void execute(ImageFile imageFile) {
                editHandler.flipHorizontal(imageFile);
            }
        }));

        this.flipVerticalCommand = flipVerticalCommand;
        flipVerticalCommand.setInstruction(new InstructionDTO(supsiFlipV, new ImageOperation(localizationController.localize("ui.toolbar.tooltip.flipV"), localizationController.localize("ui.instruction.flipV"), localizationController.localize("ui.log.flipV")) {
            @Override
            public void execute(ImageFile imageFile) {
                editHandler.flipVertical(imageFile);
            }
        }));

        this.negativeButtonCommand = negativeButtonCommand;
        negativeButtonCommand.setInstruction(new InstructionDTO(supsiNegative, new ImageOperation(localizationController.localize("ui.toolbar.tooltip.negative"), localizationController.localize("ui.instruction.negative"), localizationController.localize("ui.log.negative")) {
            @Override
            public void execute(ImageFile imageFile) {
                editHandler.negative(imageFile);
            }
        }));

        this.rotateLeftCommand = rotateLeftCommand;
        rotateLeftCommand.setInstruction(new InstructionDTO(supsiRotateL, new ImageOperation(localizationController.localize("ui.toolbar.tooltip.rotateL"), localizationController.localize("ui.instruction.rotateL"), localizationController.localize("ui.log.rotateL")) {
            @Override
            public void execute(ImageFile imageFile) {
                editHandler.rotateLeft(imageFile);
            }
        }));

        this.rotateRightCommand = rotateRightCommand;
        rotateRightCommand.setInstruction(new InstructionDTO(supsiRotateR, new ImageOperation(localizationController.localize("ui.toolbar.tooltip.rotateR"), localizationController.localize("ui.instruction.rotateR"), localizationController.localize("ui.log.rotateR")) {
            @Override
            public void execute(ImageFile imageFile) {
                editHandler.rotateRight(imageFile);
            }
        }));

        this.localizationController = localizationController;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        buttons = List.of(flipButtonH, flipButtonV, negativeButton, rotateButtonL, rotateButtonR);

        flipButtonH.getTooltip().setText(localizationController.localize("ui.toolbar.tooltip.flipH"));
        flipButtonV.getTooltip().setText(localizationController.localize("ui.toolbar.tooltip.flipV"));
        negativeButton.getTooltip().setText(localizationController.localize("ui.toolbar.tooltip.negative"));
        rotateButtonL.getTooltip().setText(localizationController.localize("ui.toolbar.tooltip.rotateL"));
        rotateButtonR.getTooltip().setText(localizationController.localize("ui.toolbar.tooltip.rotateR"));

        flipButtonH.setOnAction(e -> {
            flipHorizontalCommand.execute();
            setActiveButton(flipButtonH);
        });

        flipButtonV.setOnAction(e -> {
            flipVerticalCommand.execute();
            setActiveButton(flipButtonV);
        });

        negativeButton.setOnAction(e -> {
            negativeButtonCommand.execute();
            setActiveButton(negativeButton);
        });

        rotateButtonL.setOnAction(e -> {
            rotateLeftCommand.execute();
            setActiveButton(rotateButtonL);
        });

        rotateButtonR.setOnAction(e -> {
            rotateRightCommand.execute();
            setActiveButton(rotateButtonR);
        });
    }

    private void setActiveButton(Button activeButton) {
        // Remove 'active' and 'gray-image' from all buttons
        buttons.forEach(button -> {
            button.getStyleClass().remove("active");
            ImageView imageView = (ImageView) button.getGraphic();
            if (imageView != null) {
                imageView.getStyleClass().remove("white-image");
            }
        });

        // Set 'active' and 'gray-image' for the active button
        activeButton.getStyleClass().add("active");
        ImageView activeImageView = (ImageView) activeButton.getGraphic();
        if (activeImageView != null) {
            activeImageView.getStyleClass().add("white-image");
        }
    }
}