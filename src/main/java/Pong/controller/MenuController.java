package Pong.controller;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.model.MenuModel;
import Pong.view.MenuView;

public class MenuController extends Controller<MenuModel> implements KeyObserver {
    //private Gui gui;
    public MenuController(MenuModel model, GUI gui) {//vai receber Gui para o MenuView
        super(model, gui);
    }

    @Override
    protected void setView(GUI gui) {
        view = new MenuView(model, gui); //vai passar Gui
    }

    @Override
    public void execute(Game game) {
        draw();
    }

    @Override
    public void keyPressed(GUI.ACTION action) {
        //if action = UP moveUpOne
        //if action = DOWN moveDownOne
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