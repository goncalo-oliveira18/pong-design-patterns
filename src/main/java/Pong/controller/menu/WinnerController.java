package Pong.controller.menu;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.controller.Controller;
import Pong.controller.KeyObserver;
import Pong.model.menu.MenuModel;
import Pong.model.menu.WinnerModel;
import Pong.model.creator.factory.PlayFactory;
import Pong.state.GameState;
import Pong.state.MenuState;

import java.awt.*;
import java.io.IOException;

public class WinnerController extends Controller<WinnerModel> implements KeyObserver {
    private int flag = 0;
    public WinnerController(WinnerModel model) {
        super(model);
    }

    @Override
    public void execute(Game game, GUI gui) {
        if (flag==1){
            try{
                game.changeTerminalProperty();
            }catch(IOException e){
            }catch (FontFormatException e){
            }
            game.setState(new GameState(new PlayFactory().createModel(), game.getGUI()));
        }
        if (flag==2){
            game.setState(new MenuState(new MenuModel(), game.getGUI()));
        }
    }

    @Override
    public void moveUpOne() {

    }

    @Override
    public void moveDownOne() {

    }

    @Override
    public void moveUpTwo() {
        model.setPreviousOption();
    }

    @Override
    public void moveDownTwo() {
        model.setNextOption();

    }

    @Override
    public void enterCase() {
        if (model.selectedPlayAgain()){
            flag=1;
        }
        if(model.selectedExit()){
            flag=2;
        }
    }
}
