package Pong.model.command.menu;

import Pong.model.command.Command;

import java.awt.*;
import java.io.IOException;

public abstract class MenuCommand extends Command {
    public MenuCommand()
    {
    }

    public abstract String getText();

}
