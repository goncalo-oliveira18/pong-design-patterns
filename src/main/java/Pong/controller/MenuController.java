package Pong.controller;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.model.MenuModel;
import Pong.view.MenuView;
import com.googlecode.lanterna.input.KeyType;

public class MenuController extends Controller<MenuModel> implements KeyObserver {
    //private Gui gui;
    public MenuController(MenuModel model) {//vai receber Gui para o MenuView
        super(model);
    }

    @Override
    protected void setView() {
        view = new MenuView(model);
    }

    @Override
    public void execute(Game game, GUI gui) {
        view.draw(gui);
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
}