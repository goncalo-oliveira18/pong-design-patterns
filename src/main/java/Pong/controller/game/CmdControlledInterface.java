package Pong.controller.game;

import Pong.model.command.Command;

import java.util.ArrayList;
import java.util.List;

public interface CmdControlledInterface {
    public void executeCommands();
    public void addCommand(Command command);

}
