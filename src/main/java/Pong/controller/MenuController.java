package Pong.controller;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.model.MenuModel;

public class MenuController extends Controller<MenuModel> implements KeyObserver {
    //private Gui gui;
    public MenuController(MenuModel model) {//vai receber Gui para o MenuView
        super(model);
    }

    @Override
    public void execute(Game game, GUI gui) {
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