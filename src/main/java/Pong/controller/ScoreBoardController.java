package Pong.controller;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.model.ScoreBoardModel;

public class ScoreBoardController extends Controller<ScoreBoardModel> {
    public ScoreBoardController(ScoreBoardModel model) {
        super(model);
    }

    @Override
    public void execute(Game game, GUI gui) {
    }
}
