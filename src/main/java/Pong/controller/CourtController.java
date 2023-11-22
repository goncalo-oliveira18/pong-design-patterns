package Pong.controller;

import Pong.Game;
import Pong.model.CourtModel;
import Pong.model.MenuModel;
import Pong.model.Model;
import Pong.view.CourtView;
import Pong.view.MenuView;
import Pong.view.View;

public class CourtController extends Controller<CourtModel>{
    //private Gui gui;
    public CourtController(CourtModel courtModel) {//vai receber Gui para o MenuView
        super(courtModel);
    }
    @Override
    protected void setView(){
        view = new CourtView(getModel()); //vai passar Gui
    }
    @Override
    protected void processKey(Game game){} //will invoke CourtModel, needs game to change game status

    @Override
    public void execute(Game game) {

    }

}
