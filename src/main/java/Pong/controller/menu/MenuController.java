package Pong.controller.menu;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.controller.Controller;
import Pong.controller.KeyObserver;
import Pong.model.menu.InstructionModel;
import Pong.model.menu.MenuModel;
import Pong.model.command.Command;
import Pong.model.command.NullCommand;

import java.awt.*;
import java.io.IOException;

public abstract class MenuController<T extends MenuModel> extends Controller<T> implements KeyObserver {
    protected Command selectedCommand;
    public MenuController(T model) {
        super(model);
        selectedCommand = new NullCommand();
    }
    @Override
    public void execute(Game game, GUI gui) {
        try {
            selectedCommand.execute();
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (FontFormatException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void moveUpOne() {
        //Do nothing
    }

    @Override
    public void moveDownOne() {//Do nothing
    }

    @Override
    public void moveUpTwo() {
        model.setPreviousOption();
    }

    @Override
    public void moveDownTwo() {
        model.setNextOption();
    }
    @Override
    public void enterCase() {
        selectedCommand = model.getOption(model.getCurrentOption());
    }

}