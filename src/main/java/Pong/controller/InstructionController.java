package Pong.controller;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.model.InstructionModel;
import Pong.model.MenuModel;
import Pong.model.creator.factory.PlayFactory;
import Pong.state.GameState;
import Pong.state.InstructionState;
import Pong.state.MenuState;

public class InstructionController extends Controller<InstructionModel> implements KeyObserver{
    public InstructionController(InstructionModel model) {
        super(model);
    }
    int flag = 0;
    @Override
    public void execute(Game game, GUI gui) {
        gui.addObserver(this);
        if (flag==1) {
            game.setState(new MenuState(new MenuModel(), gui));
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
