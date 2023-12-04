package Pong.controller.menu;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.controller.Controller;
import Pong.controller.KeyObserver;
import Pong.model.menu.InstructionModel;
import Pong.model.menu.MenuModel;
import Pong.state.MenuState;

import java.awt.*;
import java.io.IOException;

public class InstructionController extends Controller<InstructionModel> implements KeyObserver {
    public InstructionController(InstructionModel model) {
        super(model);
    }
    int flag = 0;
    @Override
    public void execute(Game game, GUI gui) {
        if (flag==1) {
            try{
                game.changeTerminalProperty(Game.DEFAULT_TERMINAL_SIZE,Game.DEFAULT_FONT_SIZE);
            }catch(IOException e){
            }catch (FontFormatException e){
            }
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

    }

    @Override
    public void moveDownTwo() {

    }

    @Override
    public void enterCase() {
        if (model.selectedExit()){
            flag=1;
        }
    }
}
