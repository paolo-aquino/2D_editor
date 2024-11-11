package ch.supsi.project.frontend.dispatcher.leftpane;

import ch.supsi.project.frontend.command.FlipButtonCommand;
import ch.supsi.project.frontend.command.NegativeButtonCommand;
import ch.supsi.project.frontend.command.RotateButtonCommand;
import ch.supsi.project.frontend.controller.ImageController;
import ch.supsi.project.frontend.controller.InstructionController;
import ch.supsi.project.frontend.controller.LocalizationController;
import ch.supsi.project.frontend.dispatcher.DispatcherHandler;
import ch.supsi.project.frontend.model.*;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class ToolbarDispatcher implements DispatcherHandler {
    private final FlipButtonCommand flipHorizontalCommand;
    private final FlipButtonCommand flipVerticalCommand;
    private final NegativeButtonCommand negativeButtonCommand;
    private final RotateButtonCommand rotateLeftCommand;
    private final RotateButtonCommand rotateRightCommand;

    private final LocalizationController localizationController;
    private List<Button> buttons;

    @FXML private Button flipButtonH;
    @FXML private Button flipButtonV;
    @FXML private Button negativeButton;
    @FXML private Button rotateButtonL;
    @FXML private Button rotateButtonR;

    public ToolbarDispatcher(final ImageEditor imageEditor, final ImageController imageController, final InstructionController instructionController, final LocalizationController localizationController) {
        this.flipHorizontalCommand = new FlipButtonCommand(imageEditor, imageController, instructionController, localizationController, new FlipHorizontalOperation(localizationController.localize("ui.toolbar.tooltip.flipH"), localizationController.localize("ui.instruction.flipH"), localizationController.localize("ui.log.flipH")));
        this.flipVerticalCommand = new FlipButtonCommand(imageEditor, imageController, instructionController, localizationController, new FlipVerticalOperation(localizationController.localize("ui.toolbar.tooltip.flipV"), localizationController.localize("ui.instruction.flipV"), localizationController.localize("ui.log.flipV")));
        this.negativeButtonCommand = new NegativeButtonCommand(imageEditor, imageController, instructionController, new NegativeOperation(localizationController.localize("ui.toolbar.tooltip.negative"), localizationController.localize("ui.instruction.negative"), localizationController.localize("ui.log.negative")));
        this.rotateLeftCommand = new RotateButtonCommand(imageEditor, imageController, instructionController, localizationController, new RotateLeftOperation(localizationController.localize("ui.toolbar.tooltip.rotateL"), localizationController.localize("ui.instruction.rotateL"), localizationController.localize("ui.log.rotateL")));
        this.rotateRightCommand = new RotateButtonCommand(imageEditor, imageController, instructionController, localizationController, new RotateRightOperation(localizationController.localize("ui.toolbar.tooltip.rotateR"), localizationController.localize("ui.instruction.rotateR"), localizationController.localize("ui.log.rotateR")));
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