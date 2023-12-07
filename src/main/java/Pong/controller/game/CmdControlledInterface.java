package Pong.controller.game;

import Pong.model.command.Command;

public interface CmdControlledInterface {
    public void executeCommands();
    public void addCommand(Command command);

}
