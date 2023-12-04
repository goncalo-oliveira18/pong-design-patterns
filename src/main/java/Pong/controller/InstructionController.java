package Pong.controller;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.model.InstructionModel;
import Pong.model.MainMenuModel;
import Pong.model.command.Command;
import Pong.model.command.ExitCommand;
import Pong.model.command.ReturnMenuCommand;
import Pong.model.command.StartCommand;
import Pong.state.MenuState;

import java.awt.*;
import java.io.IOException;

public class InstructionController extends MenuController<InstructionModel> implements KeyObserver{
    public InstructionController(InstructionModel model) {
        super(model);
    }
    @Override
    public void execute(Game game, GUI gui) {
        if (flag==1) {
            Command c = new ReturnMenuCommand(game);
            try {
                c.execute();
            } catch (IOException e) {
                throw new RuntimeException(e);
            } catch (FontFormatException e) {
                throw new RuntimeException(e);
            }
        }

    }
    @Override
    public void enterCase() {
        if (model.selectedExit()){
            flag=1;
        }
    }
}
