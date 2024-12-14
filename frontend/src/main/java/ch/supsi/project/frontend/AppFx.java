package ch.supsi.project.frontend;

import ch.supsi.project.frontend.command.*;
import ch.supsi.project.frontend.composite.DispatcherComponent;
import ch.supsi.project.frontend.controller.*;
import ch.supsi.project.frontend.dispatcher.*;
import ch.supsi.project.frontend.dispatcher.centerpane.ImageViewDispatcher;
import ch.supsi.project.frontend.dispatcher.centerpane.LogHistoryDispatcher;
import ch.supsi.project.frontend.dispatcher.leftpane.*;
import ch.supsi.project.frontend.dispatcher.menubar.*;
import ch.supsi.project.frontend.dispatcher.rigthpane.*;
import ch.supsi.project.frontend.model.*;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.Objects;

public class AppFx extends Application {
    private static final int SIDE_PANE_WIDTH = 196;

    private final ImageEditor imageEditor;
    private final UserPreferences userPreferences;
    private final PropertiesModel propertiesModel;

    private final Image image;
    private final Instruction instruction;
    private final Pipeline pipeline;
    private final Log log;

    private final DispatcherComponent componentParent;
    private final DispatcherComponent componentOnLoad;
    private final DispatcherComponent componentInProgress;
    private final DispatcherComponent componentOnModified;

    //region Controllers
    private final ButtonOperationController negativeController;
    private final ButtonOperationController rotateLeftController;
    private final ButtonOperationController rotateRightController;
    private final ButtonOperationController flipHorizontalController;
    private final ButtonOperationController flipVerticalController;
    private final ButtonAddController buttonAddController;
    private final DropDrownButtonController dropDrownButtonController;
    private final EditUndoController editUndoController;
    private final LocalizationController localizationController;
    private final RunButtonController runButtonController;
    private final SaveFileMediator saveFileMediator;

    private final NewFileMediator newFileMediator;
    private final OpenFileMediator openFileMediator;
    private final SaveAsFileMediator saveAsFileMediator;
    private final QuitMediator quitMediator;
    private final AboutMediator aboutMediator;
    private final HelpMediator helpMediator;
    //private final HelpMediator helpMediator;

    //endregion

    private MenuBar menuBar;
    private VBox leftPane;
    private StackPane centerPane;
    private VBox rightPane;

    public AppFx() throws IOException, InstantiationException {
        userPreferences = UserPreferences.getInstance();
        LocalizationModel localizationModel = LocalizationModel.getInstance();
        localizationModel.init("i18n.translations", userPreferences.getLocale());
        propertiesModel = PropertiesModel.getInstance();

        imageEditor = ImageEditor.getInstance();
        image = new Image();
        instruction = new Instruction();
        pipeline = new Pipeline();
        log = new Log();

        componentParent = new DispatcherComponent(ProcessState.NOT_STARTED);
        componentOnLoad = new DispatcherComponent(ProcessState.LOADED);
        componentInProgress = new DispatcherComponent(ProcessState.IN_PROGRESS);
        componentOnModified = new DispatcherComponent(ProcessState.MODIFIED);

        componentParent.addControlComponent(componentOnLoad);
        componentParent.addControlComponent(componentInProgress);
        componentParent.addControlComponent(componentOnModified);

        negativeController = ButtonOperationController.create(instruction);
        rotateLeftController = ButtonOperationController.create(instruction);
        rotateRightController = ButtonOperationController.create(instruction);
        flipHorizontalController = ButtonOperationController.create(instruction);
        flipVerticalController = ButtonOperationController.create(instruction);
        buttonAddController = ButtonAddController.create(pipeline);
        dropDrownButtonController = DropDrownButtonController.create(pipeline);
        editUndoController = EditUndoController.create(imageEditor);
        runButtonController = RunButtonController.create(imageEditor);
        localizationController = LocalizationController.getInstance();
        localizationController.init(localizationModel);

        newFileMediator = NewFileMediator.create(imageEditor);
        openFileMediator = OpenFileMediator.create(imageEditor);
        saveFileMediator = SaveFileMediator.create(imageEditor);
        saveAsFileMediator = SaveAsFileMediator.create(imageEditor);
        quitMediator = QuitMediator.create(imageEditor);
        aboutMediator = AboutMediator.create(propertiesModel);
        helpMediator = new HelpMediator();
    }

    @Override
    public void start(Stage stage) throws IOException, InstantiationException {
        stage.setMinHeight(600);
        stage.setMinWidth(1000);

        try {
            stage.getIcons().add(new javafx.scene.image.Image(Objects.requireNonNull(getClass().getResource("/assets/images/instructionBar/supsi.png")).toExternalForm()));
        } catch (NullPointerException ignored) {}

        menuBar = menuBarInit();
        leftPane = leftPaneInit();
        centerPane = centerPaneInit(stage);
        rightPane = rightPaneInit();

        newFileMediator.setParentStage(stage);
        openFileMediator.setParentStage(stage);
        saveAsFileMediator.setParentStage(stage);
        quitMediator.setParentStage(stage);

        BorderPane borderPane = new BorderPane();
        borderPane.getStyleClass().add("border-pane");
        Scene scene = new Scene(borderPane, 900, 600);

        borderPane.setTop(menuBar);
        borderPane.setLeft(leftPane);
        borderPane.setCenter(centerPane);
        borderPane.setRight(rightPane);

        scene.getStylesheets().add(getStylesheetUrl("/styles/menubar_style.css"));
        scene.getStylesheets().add(getStylesheetUrl("/styles/borderpane_style.css"));
        scene.getStylesheets().add(getStylesheetUrl("/styles/panes_style.css"));

        stage.setTitle("2D Image Editor");
        stage.setScene(scene);
        stage.show();
    }

    private MenuBar menuBarInit() throws IOException, InstantiationException {
        MenuBar menuBar = new MenuBar();
        menuBar.setUseSystemMenuBar(true);

        NewFileCommand newFileCommand = NewFileCommand.create(newFileMediator);
        newFileCommand.setImage(image);
        newFileCommand.setPipeline(pipeline);
        newFileCommand.setLog(log);
        newFileCommand.setProcess(componentParent);

        OpenFileCommand openFileCommand = OpenFileCommand.create(openFileMediator);
        openFileCommand.setImage(image);
        openFileCommand.setProcess(componentOnLoad);

        SaveFileCommand saveFileCommand = SaveFileCommand.create(saveFileMediator);
        saveFileCommand.setImage(image);
        saveFileCommand.setComponent(componentOnModified);

        SaveAsFileCommand saveAsFileCommand = SaveAsFileCommand.create(saveAsFileMediator);
        saveAsFileCommand.setImage(image);

        QuitCommand quitCommand = QuitCommand.create(quitMediator);

        EditUndoCommand editUndoCommand = EditUndoCommand.create(editUndoController);
        editUndoCommand.setImage(image);
        editUndoCommand.setLog(log);
        editUndoCommand.setComponent(componentOnModified);

        FileMenuDispatcher fileMenuDispatcher = new FileMenuDispatcher(newFileCommand, openFileCommand, saveFileCommand, saveAsFileCommand, quitCommand,localizationController);
        componentOnLoad.addControlComponent(fileMenuDispatcher);
        componentOnModified.addControlComponent(fileMenuDispatcher);

        EditMenuDispatcher editMenuDispatcher = new EditMenuDispatcher(editUndoCommand, userPreferences, localizationController);
        componentOnModified.addControlComponent(editMenuDispatcher);


        AboutCommand aboutCommand = AboutCommand.create(aboutMediator);
        HelpCommand helpCommand = HelpCommand.create(helpMediator);
        HelpMenuDispatcher helpMenuDispatcher = new HelpMenuDispatcher(aboutCommand, helpCommand, localizationController);

        menuBar.getMenus().addAll(
                createMenu("/menubar/filemenu.fxml", localizationController.localize("ui.menu.file"), "fileMenu",
                        fileMenuDispatcher),
                createMenu("/menubar/editmenu.fxml", localizationController.localize("ui.menu.edit"), "editMenu",
                        editMenuDispatcher),
                createMenu("/menubar/helpmenu.fxml", localizationController.localize("ui.menu.help"), "helpMenu",
                        helpMenuDispatcher)
        );

        return menuBar;
    }

    private VBox leftPaneInit() throws IOException, InstantiationException {
        VBox leftPane = new VBox();
        leftPane.setPrefWidth(SIDE_PANE_WIDTH);
        leftPane.setMaxWidth(SIDE_PANE_WIDTH);
        leftPane.getStyleClass().add("side-pane");

        leftPane.setAlignment(Pos.TOP_CENTER);
        leftPane.setSpacing(20);

        ButtonOperationCommand flipHorizontalOperationCommand = ButtonOperationCommand.create(flipHorizontalController);
        ButtonOperationCommand flipVerticalOperationCommand = ButtonOperationCommand.create(flipVerticalController);
        ButtonOperationCommand negativeOperationCommand = ButtonOperationCommand.create(negativeController);
        ButtonOperationCommand rotateLeftOperationCommand = ButtonOperationCommand.create(rotateLeftController);
        ButtonOperationCommand rotateRightOperationCommand = ButtonOperationCommand.create(rotateRightController);

        ToolBar toolbar = loadFXML(
                "/leftpane/toolbar.fxml",
                new ToolbarDispatcher(flipHorizontalOperationCommand, flipVerticalOperationCommand, negativeOperationCommand, rotateLeftOperationCommand, rotateRightOperationCommand, localizationController, imageEditor)
        );

        ButtonAddCommand buttonAddCommand = ButtonAddCommand.create(buttonAddController);
        buttonAddCommand.setProcess(componentInProgress);

        InstructionDispatcher instructionDispatcher = new InstructionDispatcher(buttonAddCommand, instruction, localizationController);
        componentOnLoad.addControlComponent(instructionDispatcher);

        VBox instructionBox = loadFXML(
                "/leftpane/instruction.fxml",
                instructionDispatcher
        );
        instructionBox.setAlignment(Pos.CENTER);

        leftPane.getChildren().addAll(toolbar, instructionBox);

        return leftPane;
    }

    private StackPane centerPaneInit(final Stage stage) throws IOException {
        StackPane stackPane = new StackPane();
        stackPane.setAlignment(Pos.CENTER);

        GridPane gridPane = new GridPane();
        gridPane.setAlignment(Pos.CENTER);

        RowConstraints bottomRow = new RowConstraints();
        bottomRow.setMinHeight(5);
        bottomRow.setPrefHeight(5);
        bottomRow.setMaxHeight(300);

        RowConstraints topRow = new RowConstraints();
        topRow.prefHeightProperty().bind(stage.heightProperty().subtract(menuBar.heightProperty()));
        gridPane.getRowConstraints().addAll(topRow, bottomRow);

        StackPane imagePane = loadFXML(
                "/centerpane/imageview.fxml",
                new ImageViewDispatcher(image, localizationController)
        );
        imagePane.getStyleClass().add("object-background");

        VBox vBox = new VBox();
        vBox.getStyleClass().add("side-pane");
        vBox.setAlignment(Pos.TOP_CENTER);
        vBox.setPrefWidth(300);

        Pane resizableLine = new Pane();
        resizableLine.setId("logLine");
        resizableLine.setMaxWidth(vBox.prefWidthProperty().get());
        resizableLine.getStyleClass().add("side-pane");
        vBox.getChildren().addAll(resizableLine);

        VBox logBox = loadFXML(
                "/centerpane/logHistory.fxml",
                new LogHistoryDispatcher(log)
        );
        logBox.getStyleClass().add("object-background");

        vBox.getChildren().addAll(logBox);

        // Add the VBox to the grid (on row 1)
        gridPane.add(imagePane, 0, 0);
        gridPane.add(vBox, 0, 1);

        resizableLine.setOnMouseEntered(event -> {
            resizableLine.setCursor(Cursor.N_RESIZE);
        });

        resizableLine.setOnMouseDragged(event -> {
            // Calculate the new height relative to the grid
            double newHeight = event.getSceneY() - gridPane.localToScene(gridPane.getBoundsInLocal()).getMinY();
            double totalHeight = stage.getHeight();

            // Ensure the height remains within bounds
            if (newHeight > 0 && newHeight < totalHeight - bottomRow.getMinHeight()) {
                bottomRow.setPrefHeight(totalHeight - newHeight); // Adjust the bottom row's height
            }
        });

        resizableLine.setOnMouseReleased(event -> resizableLine.setCursor(Cursor.DEFAULT));

        stackPane.getChildren().add(gridPane);

        return stackPane;
    }

    private VBox rightPaneInit() throws IOException, InstantiationException {
        VBox rightPane = new VBox();
        rightPane.setPrefWidth(SIDE_PANE_WIDTH);
        rightPane.setMaxWidth(SIDE_PANE_WIDTH);

        rightPane.getStyleClass().add("side-pane");
        rightPane.setAlignment(Pos.TOP_CENTER);

        addSpacing(rightPane, 10);

        VBox historyList = loadFXML(
                "/rigthpane/historyList.fxml",
                new PipelineDispatcher(pipeline)
        );

        DropDownButtonCommand dropDownButtonCommand = DropDownButtonCommand.create(dropDrownButtonController);

        HBox historyButton = loadFXML(
                "/rigthpane/historyButton.fxml",
                new HistoryButtonDispatcher(dropDownButtonCommand, localizationController)
        );
        historyButton.setAlignment(Pos.CENTER);

        RunButtonCommand runButtonCommand = RunButtonCommand.create(runButtonController);
        runButtonCommand.setLog(log);
        runButtonCommand.setImage(image);
        runButtonCommand.setPipeline(pipeline);
        runButtonCommand.setComponentOnProgress(componentInProgress);
        runButtonCommand.setComponentOnModified(componentOnModified);

        RunDispatcher runDispatcher = new RunDispatcher(runButtonCommand);
        componentInProgress.addControlComponent(runDispatcher);
        VBox runButton = loadFXML(
                "/rigthpane/runButton.fxml",
                runDispatcher
        );
        runButton.setAlignment(Pos.CENTER);

        rightPane.getChildren().addAll(
                historyButton,
                historyList,
                createSpacer(20),
                runButton
        );

        return rightPane;
    }

    private String getStylesheetUrl(String stylesheetPath) {
        return Objects.requireNonNull(
                AppFx.class.getResource(stylesheetPath)
        ).toExternalForm();
    }

    private Menu createMenu(String fxmlPath, String menuTitle, String menuID, AbstractDispatcher controller)
            throws IOException {
        Menu menu = loadFXML(fxmlPath, controller);
        menu.setId(menuID);
        menu.setText(menuTitle);
        return menu;
    }

    private <T> T loadFXML(String fxmlPath, Object controller) throws IOException {
        URL resource = AppFx.class.getResource(fxmlPath);
        if (resource == null) {
            throw new IOException("FXML file not found: " + fxmlPath);
        }

        FXMLLoader loader = new FXMLLoader(resource);
        loader.setController(controller);

        return loader.load();
    }

    private void addSpacing(VBox container, double height) {
        container.getChildren().add(createSpacer(height));
    }

    private Region createSpacer(double height) {
        Region spacer = new Region();
        spacer.setPrefHeight(height);
        return spacer;
    }

    public static void main(String[] args) {
        launch(args);
    }
}