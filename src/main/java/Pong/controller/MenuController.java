package Pong.controller;

import Pong.Game;
import Pong.model.MenuModel;
import Pong.model.Model;
import Pong.view.MenuView;
import Pong.view.View;

public class MenuController extends Controller{
    //private Gui gui;
    public MenuController(Model menuModel) {//vai receber Gui para o MenuView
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

    }

}
