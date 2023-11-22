package Pong.controller;

import Pong.Game;
import Pong.model.CourtModel;
import Pong.model.MenuModel;
import Pong.model.Model;
import Pong.view.CourtView;
import Pong.view.MenuView;
import Pong.view.View;

public class CourtController extends Controller{
    //private Gui gui;
    public CourtController() {//vai receber Gui para o MenuView
        super();
    }
    @Override
    protected Model createModel(){
        return new CourtModel();
    }
    @Override
    protected View createView(){
        return new CourtView(getModel()); //vai passar Gui
    }
    @Override
    protected void processKey(Game game){} //will invoke CourtModel, needs game to change game status

}
