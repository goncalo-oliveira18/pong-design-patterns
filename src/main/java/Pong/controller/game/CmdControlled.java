package Pong.controller.game;

import Pong.controller.Controller;
import Pong.model.command.Command;

import java.awt.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public abstract class CmdControlled<T> extends Controller<T> implements CmdControlledInterface {
    protected List<Command> commandList;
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
    public void addCommand(Command command) {
        commandList.add(command);
    }
}
