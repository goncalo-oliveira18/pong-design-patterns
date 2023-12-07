package Pong.controller.menu;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.controller.Controller;
import Pong.controller.KeyObserver;
import Pong.model.menu.MenuModel;
import Pong.model.command.menu.MenuCommand;
import Pong.model.command.menu.NullCommand;

import java.awt.*;
import java.io.IOException;

public abstract class MenuController<T extends MenuModel> extends Controller<T> implements KeyObserver {
    protected MenuCommand selectedMenuCommand;
    public MenuController(T model) {
        super(model);
        selectedMenuCommand = new NullCommand();
    }
    @Override
    public void execute(Game game, GUI gui) {
        try {
            selectedMenuCommand.execute();
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (FontFormatException e) {
            throw new RuntimeException(e);
        }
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
        selectedMenuCommand = model.getOption(model.getCurrentOption());
    }

}