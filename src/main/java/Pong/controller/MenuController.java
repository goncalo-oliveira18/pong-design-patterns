package Pong.controller;

import Pong.Game;
import Pong.model.MenuModel;
import Pong.model.Model;
import Pong.view.MenuView;
import Pong.view.View;
import com.googlecode.lanterna.input.KeyType;

public class MenuController extends Controller<MenuModel> implements KeyObserver{
    //private Gui gui;
    public MenuController(MenuModel menuModel) {//vai receber Gui para o MenuView
        super(menuModel);
    }
    @Override
    protected void setView(){
        view = new MenuView(getModel()); //vai passar Gui
    }
    @Override
    protected void processKey(Game game){} //will invoke menuModel, needs game to change game status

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
