package Pong.model.command;

import java.awt.*;
import java.io.IOException;

public abstract class Command {
    public Command()
    {
    }
    public abstract void execute() throws IOException, FontFormatException;

}
