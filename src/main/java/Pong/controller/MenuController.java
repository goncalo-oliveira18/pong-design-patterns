package Pong.controller;

import Pong.Game;
import Pong.model.MenuModel;
import Pong.model.Model;
import Pong.view.MenuView;
import Pong.view.View;

public class MenuController extends Controller{
    //private Gui gui;
    public MenuController() {//vai receber Gui para o MenuView
        super();
    }
    @Override
    protected Model createModel(){
        return new MenuModel();
    }
    @Override
    protected View createView(){
        return new MenuView(getModel()); //vai passar Gui
    }
    @Override
    protected void processKey(Game game){} //will invoke menuModel, needs game to change game status

}
