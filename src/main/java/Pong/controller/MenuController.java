package Pong.controller;

import Pong.model.MenuModel;
import Pong.model.Model;
import Pong.view.MenuView;
import Pong.view.View;

public class MenuController extends Controller{
    //private Gui gui;
    private View menuView;
    private Model menuModel;
    public MenuController() {//vai receber Gui para o MenuView
        createModel();
        createView();
    }

    private void createModel(){
        menuModel = new MenuModel();
    }
    private void createView(){
        menuView = new MenuView(Model menuModel); //vai passar Gui
    }
    public void processKey(){} //will invoke menuModel
    public void draw(){} //will invoke menuView
    public void upgrade(){
       // menuModel.processKey();
       // menuView.draw();
    }

}
