package Pong.controller;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.model.InstructionModel;
import Pong.model.MainMenuModel;
import Pong.model.command.Command;
import Pong.model.command.ExitCommand;
import Pong.model.command.InstructionsCommand;
import Pong.model.command.StartCommand;
import Pong.model.creator.factory.PlayFactory;
import Pong.state.GameState;
import Pong.state.InstructionState;

import java.awt.*;
import java.io.IOException;

public class MainMenuController extends MenuController<MainMenuModel> implements KeyObserver {
    public MainMenuController(MainMenuModel model) {
        super(model);
    }

    @Override
    public void execute(Game game, GUI gui) {
        try {
            selectedCommand.execute();
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (FontFormatException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void enterCase() {
       selectedCommand = model.getOption(model.getCurrentOption());
    }
}