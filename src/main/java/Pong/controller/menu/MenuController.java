package Pong.controller.menu;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.controller.Controller;
import Pong.controller.KeyObserver;
import Pong.model.menu.InstructionModel;
import Pong.model.menu.MenuModel;
import Pong.model.creator.factory.PlayFactory;
import Pong.state.GameState;
import Pong.state.InstructionState;

import java.awt.*;
import java.io.IOException;

public class MenuController extends Controller<MenuModel> implements KeyObserver {
    private int flag=0;
    public MenuController(MenuModel model) {
        super(model);
    }

    @Override
    public void execute(Game game, GUI gui) {
        if (flag==1){
            try {
                game.changeTerminalProperty();
            } catch (IOException | FontFormatException e) {
                e.printStackTrace();
            }
            game.setState(new GameState(new PlayFactory().createModel(), game.getGUI()));
        }
        if (flag==2){
            try {
                game.changeTerminalProperty();
            } catch (IOException | FontFormatException e) {
                e.printStackTrace();
            }
            game.setState(new InstructionState(new InstructionModel(), game.getGUI()));
        }
        if (flag==3){
            game.setState(null);
        }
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

    @Override
    public void enterCase() {
        if (model.selectedStart()){
            flag=1;

        }
        if (model.selectedExit()){
            flag=2;
        }
        if (model.selectedInstructions()){
            flag=3;
        }
    }
}