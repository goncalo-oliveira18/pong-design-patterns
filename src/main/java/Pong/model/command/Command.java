package Pong.model.command;

import Pong.Game;

import java.awt.*;
import java.io.IOException;
import java.net.URISyntaxException;

public abstract class Command {
    public Command()
    {
    }

    public abstract String getText();

    public abstract void execute() throws IOException, FontFormatException;

}
