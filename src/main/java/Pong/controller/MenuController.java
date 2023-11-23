package Pong.controller;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.model.MenuModel;
import Pong.view.MenuView;

public class MenuController extends Controller<MenuModel> implements KeyObserver{
    //private Gui gui;
    public MenuController(MenuModel model, GUI gui) {//vai receber Gui para o MenuView
        super(model, gui);
    }
    @Override
    protected void setView(GUI gui){
        view = new MenuView(model, gui); //vai passar Gui
    }

    @Override
    public void execute(Game game) {
        draw();
    }

    @Override
    public void keyPressed() {
        //if action = UP moveUp
        //if action = DOWN moveDown
    }

    @Override
    public void moveUp() {
        model.setPreviousOption();
    }

    @Override
    public void moveDown() {
        model.setNextOption();
    }
}
