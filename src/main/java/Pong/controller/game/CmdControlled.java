package Pong.controller.game;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.controller.Controller;
import Pong.model.Model;
import Pong.model.command.Command;

import java.awt.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public abstract class CmdControlled<T extends Model> extends Controller<T> implements CmdControlledInterface {
    List<Command> commandList;
    public CmdControlled(T model){
        super(model);
        commandList = new ArrayList<>();
    }
    @Override
    public void executeCommands(){
        while(!commandList.isEmpty()){
            try {
                commandList.get(0).execute();
            } catch (IOException e) {
                throw new RuntimeException(e);
            } catch (FontFormatException e) {
                throw new RuntimeException(e);
            }
            commandList.remove(0);
        }
    }
    @Override
    public abstract void execute(Game game, GUI gui);

    @Override
    public void addCommand(Command command) {
        commandList.add(command);
    }
}
