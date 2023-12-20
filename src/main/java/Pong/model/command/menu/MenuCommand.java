package Pong.model.command.menu;

import Pong.model.command.Command;

import java.awt.*;
import java.io.IOException;

public abstract class MenuCommand extends Command {
    public MenuCommand()
    {
    }
    @Override
    public abstract void execute() throws IOException, FontFormatException;

    public abstract String getText();

}
