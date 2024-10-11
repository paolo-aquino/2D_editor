package ch.supsi.project.backend.images;

//This interface is used for the command pattern, we will create some command classes for the edit operations: invert, rotate and flip so that we can instantiate them and call only the execute method.

public interface ImageCommand {
    void execute(ImageFile imageFile);
}
